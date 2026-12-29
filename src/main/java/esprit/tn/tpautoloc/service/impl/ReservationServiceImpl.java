package esprit.tn.tpautoloc.service.impl;

import esprit.tn.tpautoloc.web.dto.TopClientDTO;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import esprit.tn.tpautoloc.domain.Reservation;
import esprit.tn.tpautoloc.domain.Client;
import esprit.tn.tpautoloc.domain.Vehicule;
import esprit.tn.tpautoloc.domain.Contrat;
import esprit.tn.tpautoloc.domain.enums.StatutReservation;
import esprit.tn.tpautoloc.exception.ResourceNotFoundException;
import esprit.tn.tpautoloc.repository.IReservationRepository;
import esprit.tn.tpautoloc.repository.IClientRepository;
import esprit.tn.tpautoloc.repository.IVehiculeRepository;
import esprit.tn.tpautoloc.repository.IContratRepository;
import esprit.tn.tpautoloc.service.IReservationService;
import esprit.tn.tpautoloc.service.factory.TarificationStrategyFactory;
import esprit.tn.tpautoloc.service.factory.NotificationFactory;
import esprit.tn.tpautoloc.service.factory.NotificationFactory.NotificationEvent;
import esprit.tn.tpautoloc.service.strategy.ITarificationStrategy;
import esprit.tn.tpautoloc.web.dto.ReservationRequestDTO;
import esprit.tn.tpautoloc.web.dto.ReservationResponseDTO;
import esprit.tn.tpautoloc.web.mapper.ReservationMapper;

/**
 * ReservationServiceImpl - REFACTORISÉ pour DTOs
 * Accepte ReservationRequestDTO, retourne ReservationResponseDTO
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IContratRepository contratRepository;
    private final ReservationMapper reservationMapper;
    private final TarificationStrategyFactory tarificationStrategyFactory;
    private final NotificationFactory notificationFactory;

    @Override
    public ReservationResponseDTO create(ReservationRequestDTO dto) {
        // Convertir DTO en entité
        Reservation reservation = reservationMapper.requestToEntity(dto);

        // Valider les dates
        if (reservation.getDateDebut() != null && reservation.getDateFin() != null) {
            if (reservation.getDateFin().isBefore(reservation.getDateDebut())) {
                throw new IllegalArgumentException(
                        "La date de fin ne peut pas être antérieure à la date de début");
            }
        }

        // Charger les entités gérées
        if (dto.getClientId() != null) {
            Client client = clientRepository.findById(dto.getClientId())
                    .orElseThrow(() -> new ResourceNotFoundException("Client", dto.getClientId()));
            reservation.setClient(client);
        }

        if (dto.getVehiculeId() != null) {
            Vehicule vehicule = vehiculeRepository.findById(dto.getVehiculeId())
                    .orElseThrow(() -> new ResourceNotFoundException("Vehicule", dto.getVehiculeId()));
            reservation.setVehicule(vehicule);
        }

        if (dto.getContratId() != null) {
            Contrat contrat = contratRepository.findById(dto.getContratId())
                    .orElseThrow(() -> new ResourceNotFoundException("Contrat", dto.getContratId()));
            reservation.setContrat(contrat);
        }

        // 1. Calculer le tarif avec Strategy Pattern
        double tarif = calculerTarif(reservation);
        log.info("Tarif calculé pour la réservation: {}€", tarif);

        // 2. Sauvegarder la réservation
        Reservation saved = reservationRepository.save(reservation);

        // 3. Notifier tous les canaux avec Observer Pattern
        notifierReservationCreated(saved);

        // 4. Convertir en DTO de réponse et retourner
        ReservationResponseDTO response = reservationMapper.toResponseDto(saved);
        response.setTarifEstime(tarif);
        
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationResponseDTO findById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
        
        // Convertir en DTO de réponse
        return reservationMapper.toResponseDto(reservation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findAll() {
        return reservationRepository.findAll()
                .stream()
                .map(reservationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public ReservationResponseDTO update(Long id, Reservation reservation) {
        Reservation existant = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
                
        if (reservation.getDateDebut() != null) {
            existant.setDateDebut(reservation.getDateDebut());
        }
        if (reservation.getDateFin() != null && existant.getDateDebut() != null && 
                reservation.getDateFin().isBefore(existant.getDateDebut())) {
            throw new IllegalArgumentException(
                    "La date de fin ne peut pas être antérieure à la date de début");
        }
        if (reservation.getDateFin() != null) {
            existant.setDateFin(reservation.getDateFin());
        }
        if (reservation.getStatut() != null) {
            existant.setStatut(reservation.getStatut());
        }

        Reservation updated = reservationRepository.save(existant);
        
        // Notifier la modification
        notifierReservationUpdated(updated);

        // Convertir en DTO de réponse
        return reservationMapper.toResponseDto(updated);
    }

    @Override
    public void deleteById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
        
        reservationRepository.deleteById(id);
        
        // Notifier la suppression
        notifierReservationDeleted(reservation);
    }

    /**
     * Calcule le tarif avec Strategy Pattern
     */
    private double calculerTarif(Reservation reservation) {
        ITarificationStrategy strategy = tarificationStrategyFactory.resoudre(reservation);
        double tarif = strategy.calculerTarif(
                reservation.getVehicule(),
                reservation
        );

        log.debug("Stratégie appliquée: {}", strategy.getCode());
        return tarif;
    }

    /**
     * Notifie tous les observateurs avec Observer Pattern
     */
    private void notifierReservationCreated(Reservation reservation) {
        NotificationEvent event = new NotificationEvent("CREATED", reservation);
        notificationFactory.notifierTousLesCanaux(event);
    }

    private void notifierReservationUpdated(Reservation reservation) {
        NotificationEvent event = new NotificationEvent("UPDATED", reservation);
        notificationFactory.notifierTousLesCanaux(event);
    }

    private void notifierReservationDeleted(Reservation reservation) {
        NotificationEvent event = new NotificationEvent("DELETED", reservation);
        notificationFactory.notifierTousLesCanaux(event);
    }

    @Override
    public ReservationResponseDTO affecterContrat(Long reservationId, Long contratId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        
        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", contratId));
        
        // Affecter le contrat à la réservation
        reservation.setContrat(contrat);
        Reservation updated = reservationRepository.save(reservation);
        
        return reservationMapper.toResponseDto(updated);
    }

    @Override
    public ReservationResponseDTO affecterVehicule(Long reservationId, Long vehiculeId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));
        
        // Affecter le véhicule à la réservation
        reservation.setVehicule(vehicule);
        Reservation updated = reservationRepository.save(reservation);
        
        return reservationMapper.toResponseDto(updated);
    }

    @Override
    public ReservationResponseDTO affecterClient(Long reservationId, Long clientId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client", clientId));
        
        // Affecter le client à la réservation
        reservation.setClient(client);
        Reservation updated = reservationRepository.save(reservation);
        
        return reservationMapper.toResponseDto(updated);
    }

    @Override
    public ReservationResponseDTO desaffecterContrat(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        
        // Enlever le contrat de la réservation
        reservation.setContrat(null);
        Reservation updated = reservationRepository.save(reservation);
        
        return reservationMapper.toResponseDto(updated);
    }

    @Override
    public ReservationResponseDTO desaffecterVehicule(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        
        // Enlever le véhicule de la réservation
        reservation.setVehicule(null);
        Reservation updated = reservationRepository.save(reservation);
        
        return reservationMapper.toResponseDto(updated);
    }

    @Override
    public ReservationResponseDTO desaffecterClient(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        
        // Enlever le client de la réservation
        reservation.setClient(null);
        Reservation updated = reservationRepository.save(reservation);
        
        return reservationMapper.toResponseDto(updated);
    }

    // ====== RECHERCHE 3.1 : Méthodes pour les requêtes avancées ======

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByClientId(Long clientId) {
        return reservationRepository.findByClientIdClient(clientId)
                .stream()
                .map(reservationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByVehiculeIdAndStatutNot(Long vehiculeId, StatutReservation statut) {
        return reservationRepository.findByVehiculeIdVehiculeAndStatutNot(vehiculeId, statut)
                .stream()
                .map(reservationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByStatut(StatutReservation statut) {
        return reservationRepository.findByStatut(statut)
                .stream()
                .map(reservationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByDateDebutBetween(LocalDate debut, LocalDate fin) {
        return reservationRepository.findByDateDebutBetween(debut, fin)
                .stream()
                .map(reservationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByDateFinAfter(LocalDate date) {
        return reservationRepository.findByDateFinAfter(date)
                .stream()
                .map(reservationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByStatutAndAgenceId(StatutReservation statut, Long agenceId) {
        return reservationRepository.findByStatutAndVehiculeAgenceIdAgence(statut, agenceId)
                .stream()
                .map(reservationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByVehiculeIdAndStatut(Long vehiculeId, StatutReservation statut) {
        return reservationRepository.existsByVehiculeIdVehiculeAndStatut(vehiculeId, statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TopClientDTO> topClients(Pageable pageable) {
        return reservationRepository.topClients(pageable);
    }
}

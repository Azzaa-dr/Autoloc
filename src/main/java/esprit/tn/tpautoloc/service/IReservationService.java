package esprit.tn.tpautoloc.service;

import esprit.tn.tpautoloc.web.dto.TopClientDTO;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.time.LocalDate;
import esprit.tn.tpautoloc.domain.Reservation;
import esprit.tn.tpautoloc.domain.enums.StatutReservation;
import esprit.tn.tpautoloc.web.dto.ReservationRequestDTO;
import esprit.tn.tpautoloc.web.dto.ReservationResponseDTO;

/**
 * IReservationService - Interface pour gérer les réservations
 * Utilise ReservationRequestDTO pour les entrées
 * Utilise ReservationResponseDTO pour les sorties
 */
public interface IReservationService {
    /**
     * Créer une réservation à partir d'une requête DTO
     * @param dto les données de la requête
     * @return la réservation créée (DTO de réponse)
     */
    ReservationResponseDTO create(ReservationRequestDTO dto);

    /**
     * Récupérer une réservation par ID
     * @param id l'ID de la réservation
     * @return la réservation (DTO de réponse)
     */
    ReservationResponseDTO findById(Long id);

    /**
     * Récupérer toutes les réservations
     * @return liste des réservations (DTOs de réponse)
     */
    List<ReservationResponseDTO> findAll();

    /**
     * Modifier une réservation
     * @param id l'ID de la réservation
     * @param reservation les données modifiées
     * @return la réservation modifiée (DTO de réponse)
     */
    ReservationResponseDTO update(Long id, Reservation reservation);

    /**
     * Supprimer une réservation
     * @param id l'ID de la réservation
     */
    void deleteById(Long id);

    /**
     * Affecter un contrat à une réservation
     * @param reservationId l'ID de la réservation
     * @param contratId l'ID du contrat
     * @return la réservation modifiée (DTO de réponse)
     */
    ReservationResponseDTO affecterContrat(Long reservationId, Long contratId);

    /**
     * Affecter un véhicule à une réservation
     * @param reservationId l'ID de la réservation
     * @param vehiculeId l'ID du véhicule
     * @return la réservation modifiée (DTO de réponse)
     */
    ReservationResponseDTO affecterVehicule(Long reservationId, Long vehiculeId);

    /**
     * Affecter un client à une réservation
     * @param reservationId l'ID de la réservation
     * @param clientId l'ID du client
     * @return la réservation modifiée (DTO de réponse)
     */
    ReservationResponseDTO affecterClient(Long reservationId, Long clientId);

    /**
     * Désaffecter le contrat d'une réservation
     * @param reservationId l'ID de la réservation
     * @return la réservation modifiée (DTO de réponse)
     */
    ReservationResponseDTO desaffecterContrat(Long reservationId);

    /**
     * Désaffecter le véhicule d'une réservation
     * @param reservationId l'ID de la réservation
     * @return la réservation modifiée (DTO de réponse)
     */
    ReservationResponseDTO desaffecterVehicule(Long reservationId);

    /**
     * Désaffecter le client d'une réservation
     * @param reservationId l'ID de la réservation
     * @return la réservation modifiée (DTO de réponse)
     */
    ReservationResponseDTO desaffecterClient(Long reservationId);

    // ====== RECHERCHE 3.1 : Méthodes pour les requêtes avancées ======

    /**
     * Recherche 3.1: Trouver toutes les réservations d'un client
     */
    List<ReservationResponseDTO> findByClientId(Long clientId);

    /**
     * Recherche 3.1: Trouver réservations d'un véhicule avec statut différent
     */
    List<ReservationResponseDTO> findByVehiculeIdAndStatutNot(Long vehiculeId, StatutReservation statut);

    /**
     * Recherche 3.1: Trouver réservations avec un statut donné
     */
    List<ReservationResponseDTO> findByStatut(StatutReservation statut);

    /**
     * Recherche 3.1: Trouver réservations entre deux dates
     */
    List<ReservationResponseDTO> findByDateDebutBetween(LocalDate debut, LocalDate fin);

    /**
     * Recherche 3.1: Trouver réservations après une date donnée
     */
    List<ReservationResponseDTO> findByDateFinAfter(LocalDate date);

    /**
     * Recherche 3.1: Trouver réservations avec statut et agence
     */
    List<ReservationResponseDTO> findByStatutAndAgenceId(StatutReservation statut, Long agenceId);

    /**
     * Recherche 3.1: Vérifier existence réservation avec véhicule et statut
     */
    boolean existsByVehiculeIdAndStatut(Long vehiculeId, StatutReservation statut);

    /**
     * Exercice 8.1 : top clients par nombre de réservations
     */
    List<TopClientDTO> topClients(Pageable pageable);
}

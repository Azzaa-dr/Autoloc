package esprit.tn.tpautoloc.repository;

import esprit.tn.tpautoloc.web.dto.TopClientDTO;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import esprit.tn.tpautoloc.domain.Reservation;
import esprit.tn.tpautoloc.domain.enums.StatutReservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    
    /**
     * Trouver toutes les réservations d'un client donné
     */
    List<Reservation> findByClientIdClient(Long idClient);
    
    /**
     * Trouver toutes les réservations d'un véhicule avec un statut différent de celui donné
     */
    List<Reservation> findByVehiculeIdVehiculeAndStatutNot(Long vehiculeId, StatutReservation statut);
    
    /**
     * Trouver toutes les réservations avec un statut donné
     */
    List<Reservation> findByStatut(StatutReservation statut);
    
    /**
     * Trouver toutes les réservations dont la date de début est entre deux dates
     */
    List<Reservation> findByDateDebutBetween(LocalDate debut, LocalDate fin);
    
    /**
     * Trouver toutes les réservations dont la date de fin est après une date donnée
     */
    List<Reservation> findByDateFinAfter(LocalDate date);
    
    /**
     * Trouver toutes les réservations avec un statut donné et une agence donnée
     */
    List<Reservation> findByStatutAndVehiculeAgenceIdAgence(StatutReservation statut, Long agenceId);
    
    /**
     * Vérifier si existe une réservation pour un véhicule avec un statut donné
     */
    boolean existsByVehiculeIdVehiculeAndStatut(Long vehiculeId, StatutReservation statut);

    /**
     * Exercice 8.1 : top clients par nombre de réservations (ordre décroissant).
     * Le Pageable limite le nombre de lignes (ex. PageRequest.of(0, 5)).
     */
    @Query("""
            SELECT new esprit.tn.tpautoloc.web.dto.TopClientDTO(
                c.idClient, c.nom, c.prenom, COUNT(r))
            FROM Reservation r
            JOIN r.client c
            GROUP BY c.idClient, c.nom, c.prenom
            ORDER BY COUNT(r) DESC
            """)
    List<TopClientDTO> topClients(Pageable pageable);
}

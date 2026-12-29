package esprit.tn.tpautoloc.web.dto;

import esprit.tn.tpautoloc.domain.enums.StatutReservation;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

/**
 * DTO pour les RÉPONSES de Reservation
 * Contient les données de réponse + informations complètes des associations
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDTO {

    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    // Données de réponse des associations
    // Client
    private Long clientId;
    private String clientNomComplet; // Nom + Prénom
    
    // Vehicule
    private Long vehiculeId;
    private String vehiculeImmatriculation;
    private String vehiculeMarque;
    
    // Tarif estimé
    private Double tarifEstime;
}

package esprit.tn.tpautoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import esprit.tn.tpautoloc.domain.enums.StatutReservation;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {

    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    
    // Accepter les IDs au lieu des entités complètes
    private Long idClient;
    private Long idVehicule;
    private Long idContrat;
}

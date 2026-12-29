package esprit.tn.tpautoloc.web.dto;

import esprit.tn.tpautoloc.domain.enums.StatutReservation;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.FutureOrPresent;
import java.time.LocalDate;

/**
 * DTO pour les REQUÊTES de création/modification de Reservation
 * PARTIE 5: Validation des données
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRequestDTO {

    @FutureOrPresent(message = "La date de début doit être actuelle ou future")
    private LocalDate dateDebut;

    @FutureOrPresent(message = "La date de fin doit être actuelle ou future")
    private LocalDate dateFin;

    private StatutReservation statut;

    // IDs des relations (obligatoires)
    @NotNull(message = "L'identifiant du client est obligatoire")
    private Long clientId;

    @NotNull(message = "L'identifiant du véhicule est obligatoire")
    private Long vehiculeId;

    private Long contratId;
}

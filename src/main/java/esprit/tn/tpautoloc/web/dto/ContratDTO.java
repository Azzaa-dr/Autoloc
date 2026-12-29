package esprit.tn.tpautoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO pour Contrat
 * PARTIE 5: Validation des données
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratDTO {

    private Long idContrat;
    private LocalDate dateSignature;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    @Positive(message = "Le montant total doit être positif ou nul selon la règle métier retenue")
    private BigDecimal montantTotal;

    private String description;
    private Boolean valide;

    // Relations simplifiées
    private Long clientId;
    private Long reservationId;
}

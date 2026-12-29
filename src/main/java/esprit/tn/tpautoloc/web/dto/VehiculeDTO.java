package esprit.tn.tpautoloc.web.dto;

import esprit.tn.tpautoloc.domain.enums.CategorieVehicule;
import esprit.tn.tpautoloc.domain.enums.StatutVehicule;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.List;

/**
 * DTO pour Vehicule
 * PARTIE 5: Validation des données
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    private Long idVehicule;

    @NotBlank(message = "L'immatriculation est obligatoire")
    private String immatriculation;

    @NotBlank(message = "La marque est obligatoire")
    private String marque;

    @NotBlank(message = "Le modèle est obligatoire")
    private String modele;

    @NotNull(message = "La catégorie est obligatoire")
    private CategorieVehicule categorie;

    @NotNull(message = "Le tarif journalier est obligatoire")
    @Positive(message = "Le tarif journalier doit être strictement positif")
    private BigDecimal tarifJournalier;

    @NotNull(message = "L'identifiant de l'agence est obligatoire")
    private StatutVehicule statut;

    // Relations simplifiées
    private Long agenceId;
    private List<Long> reservationIds;
    private List<Long> maintenanceIds;
    private List<Long> equipementIds;
}

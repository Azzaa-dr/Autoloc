package esprit.tn.tpautoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * DTO pour Agence
 * PARTIE 5: Validation des données
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceDTO {

    private Long idAgence;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "La ville est obligatoire")
    private String ville;

    @NotBlank(message = "L'adresse est obligatoire")
    private String adresse;

    private String telephone;

    // Relations simplifiées (optionnel)
    private List<Long> employeIds;
    private List<Long> vehiculeIds;
}

package esprit.tn.tpautoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

/**
 * DTO pour Equipement
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipementDTO {

    private Long idEquipement;
    private String nom;
    private String description;

    // Relation simplifiée (véhicules qui ont cet équipement)
    private List<Long> vehiculeIds;
}

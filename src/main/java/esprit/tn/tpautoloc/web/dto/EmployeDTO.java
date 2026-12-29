package esprit.tn.tpautoloc.web.dto;

import esprit.tn.tpautoloc.domain.enums.RoleEmploye;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO pour Employe
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDTO {

    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;

    // Relation simplifiée
    private Long agenceId;
}

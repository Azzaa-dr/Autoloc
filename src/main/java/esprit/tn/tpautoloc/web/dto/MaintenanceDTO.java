package esprit.tn.tpautoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

/**
 * DTO pour Maintenance
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceDTO {

    private Long idMaintenance;
    private String description;
    private LocalDate dateMaintenance;
    private Double coutMaintenance;

    // Relation simplifiée
    private Long vehiculeId;
}

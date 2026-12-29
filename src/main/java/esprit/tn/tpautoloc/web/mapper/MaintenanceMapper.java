package esprit.tn.tpautoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import esprit.tn.tpautoloc.domain.Maintenance;
import esprit.tn.tpautoloc.web.dto.MaintenanceDTO;


@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(target = "vehiculeId", source = "vehicule.idVehicule")
    MaintenanceDTO toDto(Maintenance maintenance);

    @Mapping(target = "idMaintenance", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "dateDebut", source = "dateMaintenance")
    @Mapping(target = "dateFin", ignore = true)
    @Mapping(target = "description", source = "description")
    Maintenance toEntity(MaintenanceDTO dto);
}

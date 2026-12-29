package esprit.tn.tpautoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import esprit.tn.tpautoloc.domain.Equipement;
import esprit.tn.tpautoloc.web.dto.EquipementDTO;


@Mapper(componentModel = "spring")
public interface EquipementMapper {

    @Mapping(target = "vehiculeIds", ignore = true)
    EquipementDTO toDto(Equipement equipement);

    @Mapping(target = "idEquipement", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "libelle", source = "nom")
    Equipement toEntity(EquipementDTO dto);
}

package esprit.tn.tpautoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import esprit.tn.tpautoloc.domain.Agence;
import esprit.tn.tpautoloc.web.dto.AgenceDTO;


@Mapper(componentModel = "spring")
public interface AgenceMapper {

    @Mapping(target = "employeIds", ignore = true)
    @Mapping(target = "vehiculeIds", ignore = true)
    AgenceDTO toDTO(Agence agence);

    List<AgenceDTO> toDTOList(List<Agence> agences);

    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "employes", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "nom", source = "nom")
    @Mapping(target = "ville", source = "ville")
    @Mapping(target = "adresse", source = "adresse")
    @Mapping(target = "telephone", source = "telephone")
    Agence toEntity(AgenceDTO dto);
}

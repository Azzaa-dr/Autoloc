package esprit.tn.tpautoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import esprit.tn.tpautoloc.domain.Employe;
import esprit.tn.tpautoloc.web.dto.EmployeDTO;


@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(target = "agenceId", source = "agence.idAgence")
    EmployeDTO toDTO(Employe employe);

    List<EmployeDTO> toDTOList(List<Employe> employes);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "nom", source = "nom")
    @Mapping(target = "prenom", source = "prenom")
    @Mapping(target = "role", source = "role")
    Employe toEntity(EmployeDTO dto);
}

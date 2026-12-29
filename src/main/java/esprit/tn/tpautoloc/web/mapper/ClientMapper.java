package esprit.tn.tpautoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import esprit.tn.tpautoloc.domain.Client;
import esprit.tn.tpautoloc.web.dto.ClientDTO;


@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "reservationIds", ignore = true)
    @Mapping(target = "contratIds", ignore = true)
    ClientDTO toDTO(Client client);

    List<ClientDTO> toDTOList(List<Client> clients);

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "contrats", ignore = true)
    @Mapping(target = "nom", source = "nom")
    @Mapping(target = "prenom", source = "prenom")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "numTelephone", source = "numTelephone")
    @Mapping(target = "numPermis", source = "numPermis")
    @Mapping(target = "adresse", source = "adresse")
    @Mapping(target = "dateInscription", source = "dateInscription")
    Client toEntity(ClientDTO dto);
}

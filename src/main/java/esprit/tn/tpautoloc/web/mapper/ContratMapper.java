package esprit.tn.tpautoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import esprit.tn.tpautoloc.domain.Contrat;
import esprit.tn.tpautoloc.web.dto.ContratDTO;


@Mapper(componentModel = "spring")
public interface ContratMapper {

    @Mapping(target = "clientId", source = "client.idClient")
    @Mapping(target = "reservationId", source = "reservation.idReservation")
    ContratDTO toDTO(Contrat contrat);

    List<ContratDTO> toDTOList(List<Contrat> contrats);

    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "dateSignature", source = "dateSignature")
    @Mapping(target = "dateDebut", source = "dateDebut")
    @Mapping(target = "dateFin", source = "dateFin")
    @Mapping(target = "montantTotal", source = "montantTotal")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "paiements", ignore = true)
    @Mapping(target = "valide", source = "valide")
    Contrat toEntity(ContratDTO dto);
}

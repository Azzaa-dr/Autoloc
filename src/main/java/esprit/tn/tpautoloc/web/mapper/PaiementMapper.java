package esprit.tn.tpautoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import esprit.tn.tpautoloc.domain.Paiement;
import esprit.tn.tpautoloc.web.dto.PaiementDTO;


@Mapper(componentModel = "spring")
public interface PaiementMapper {

    @Mapping(target = "contratId", source = "contrat.idContrat")
    PaiementDTO toDto(Paiement paiement);

    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    @Mapping(target = "montant", source = "montant")
    @Mapping(target = "datePaiement", source = "datePaiement")
    @Mapping(target = "modePaiement", source = "modePaiement")
    Paiement toEntity(PaiementDTO dto);
}

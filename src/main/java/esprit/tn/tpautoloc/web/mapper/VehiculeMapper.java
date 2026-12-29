package esprit.tn.tpautoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import esprit.tn.tpautoloc.domain.Vehicule;
import esprit.tn.tpautoloc.web.dto.VehiculeDTO;


@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "agenceId", source = "agence.idAgence")
    @Mapping(target = "reservationIds", ignore = true)
    @Mapping(target = "maintenanceIds", ignore = true)
    @Mapping(target = "equipementIds", ignore = true)
    VehiculeDTO toDTO(Vehicule vehicule);

    List<VehiculeDTO> toDTOList(List<Vehicule> vehicules);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    // Les champs suivants SONT mappés du DTO
    @Mapping(target = "immatriculation", source = "immatriculation")
    @Mapping(target = "marque", source = "marque")
    @Mapping(target = "modele", source = "modele")
    @Mapping(target = "categorie", source = "categorie")
    @Mapping(target = "tarifJournalier", source = "tarifJournalier")
    @Mapping(target = "statut", source = "statut")
    Vehicule toEntity(VehiculeDTO dto);
}

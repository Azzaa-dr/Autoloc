package esprit.tn.tpautoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import esprit.tn.tpautoloc.domain.Reservation;
import esprit.tn.tpautoloc.web.dto.ReservationRequestDTO;
import esprit.tn.tpautoloc.web.dto.ReservationResponseDTO;


@Mapper(componentModel = "spring")
public interface ReservationMapper {


    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Reservation requestToEntity(ReservationRequestDTO dto);


    @Mapping(target = "clientId", source = "client.idClient")
    @Mapping(target = "clientNomComplet", expression = "java(reservation.getClient() != null ? reservation.getClient().getPrenom() + \" \" + reservation.getClient().getNom() : \"\")")
    @Mapping(target = "vehiculeId", source = "vehicule.idVehicule")
    @Mapping(target = "vehiculeImmatriculation", source = "vehicule.immatriculation")
    @Mapping(target = "vehiculeMarque", source = "vehicule.marque")
    @Mapping(target = "tarifEstime", ignore = true)
    ReservationResponseDTO toResponseDto(Reservation reservation);
}

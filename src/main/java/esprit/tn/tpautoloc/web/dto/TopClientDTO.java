package esprit.tn.tpautoloc.web.dto;

/**
 * Atelier 8 - Exercice 8.1 : client + nombre de réservations
 */
public record TopClientDTO(Long clientId, String nom, String prenom, Long nombreReservations) {
}

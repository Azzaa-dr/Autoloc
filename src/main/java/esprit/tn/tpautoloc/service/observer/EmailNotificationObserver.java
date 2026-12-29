package esprit.tn.tpautoloc.service.observer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import esprit.tn.tpautoloc.domain.Reservation;

/**
 * Observer Pattern - Implémentation Email
 * Envoie des notifications par email
 */
@Slf4j
@Component
public class EmailNotificationObserver implements IReservationObserver {

    @Override
    public void onReservationCreated(Reservation reservation) {
        String email = reservation.getClient() != null ? 
                reservation.getClient().getEmail() : "unknown@example.com";
        log.info("📧 [EMAIL] Confirmation de réservation envoyée à: {}", email);
        if (reservation.getContrat() != null) {
            log.debug("Numéro de contrat: {}", reservation.getContrat().getIdContrat());
        }
    }

    @Override
    public void onReservationUpdated(Reservation reservation) {
        String email = reservation.getClient() != null ? 
                reservation.getClient().getEmail() : "unknown@example.com";
        log.info("📧 [EMAIL] Modification de réservation notifiée à: {}", email);
    }

    @Override
    public void onReservationDeleted(Reservation reservation) {
        String email = reservation.getClient() != null ? 
                reservation.getClient().getEmail() : "unknown@example.com";
        log.info("📧 [EMAIL] Annulation de réservation notifiée à: {}", email);
    }

    @Override
    public String getCanal() {
        return "EMAIL";
    }
}

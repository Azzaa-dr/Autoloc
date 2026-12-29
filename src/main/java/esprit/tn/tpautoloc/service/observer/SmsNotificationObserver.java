package esprit.tn.tpautoloc.service.observer;

import org.springframework.stereotype.Component;
import esprit.tn.tpautoloc.domain.Reservation;

/**
 * Observer Pattern - Implémentation SMS
 * Envoie des notifications par SMS
 */
@Component
public class SmsNotificationObserver implements IReservationObserver {

    @Override
    public void onReservationCreated(Reservation reservation) {
        // Code à faire
        String phone = reservation.getClient() != null ? 
                reservation.getClient().getNumeroTelephone() : "unknown";
        System.out.println("📱 [SMS] Confirmation de réservation envoyée à: " + phone);
    }

    @Override
    public void onReservationUpdated(Reservation reservation) {
        // Code à faire
        String phone = reservation.getClient() != null ? 
                reservation.getClient().getNumeroTelephone() : "unknown";
        System.out.println("📱 [SMS] Modification de réservation notifiée à: " + phone);
    }

    @Override
    public void onReservationDeleted(Reservation reservation) {
        // Code à faire
        String phone = reservation.getClient() != null ? 
                reservation.getClient().getNumeroTelephone() : "unknown";
        System.out.println("📱 [SMS] Annulation de réservation notifiée à: " + phone);
    }

    @Override
    public String getCanal() {
        return "SMS";
    }
}

package esprit.tn.tpautoloc.service.observer;

import org.springframework.stereotype.Component;
import esprit.tn.tpautoloc.domain.Reservation;

/**
 * Observer Pattern - Implémentation Notification Push
 * Envoie des notifications push (app mobile)
 */
@Component
public class PushNotificationObserver implements IReservationObserver {

    @Override
    public void onReservationCreated(Reservation reservation) {
        // Code à faire
        System.out.println("🔔 [PUSH] Réservation confirmée! Vérifiez votre application mobile.");
    }

    @Override
    public void onReservationUpdated(Reservation reservation) {
        // Code à faire
        System.out.println("🔔 [PUSH] Votre réservation a été mise à jour.");
    }

    @Override
    public void onReservationDeleted(Reservation reservation) {
        // Code à faire
        System.out.println("🔔 [PUSH] Votre réservation a été annulée.");
    }

    @Override
    public String getCanal() {
        return "PUSH";
    }
}

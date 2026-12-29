package esprit.tn.tpautoloc.service.factory;

import org.springframework.stereotype.Component;
import esprit.tn.tpautoloc.service.observer.IReservationObserver;
import esprit.tn.tpautoloc.service.observer.EmailNotificationObserver;
import esprit.tn.tpautoloc.service.observer.SmsNotificationObserver;
import esprit.tn.tpautoloc.service.observer.PushNotificationObserver;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.Arrays;

/**
 * Factory Pattern - FACTORY METHOD
 * Crée et gère les observateurs de notification.
 * Permet d'obtenir le bon canal de notification sans exposer les classes concrètes.
 */
@Component
@AllArgsConstructor
public class NotificationFactory {

    private final EmailNotificationObserver emailNotificationObserver;
    private final SmsNotificationObserver smsNotificationObserver;
    private final PushNotificationObserver pushNotificationObserver;

    /**
     * Crée un observateur selon le canal spécifié
     *
     * @param canal le type de canal (EMAIL, SMS, PUSH)
     * @return l'observateur approprié
     */
    public IReservationObserver creerObservateur(String canal) {
        // Code à faire
        if (canal == null) {
            return emailNotificationObserver; // Par défaut
        }

        switch (canal.toUpperCase()) {
            case "EMAIL":
                return emailNotificationObserver;
            case "SMS":
                return smsNotificationObserver;
            case "PUSH":
                return pushNotificationObserver;
            default:
                return emailNotificationObserver;
        }
    }

    /**
     * Retourne tous les observateurs disponibles
     *
     * @return liste de tous les canaux de notification
     */
    public List<IReservationObserver> getTousLesObservateurs() {
        // Code à faire
        return Arrays.asList(
                emailNotificationObserver,
                smsNotificationObserver,
                pushNotificationObserver
        );
    }

    /**
     * Notifie sur tous les canaux disponibles
     *
     * @param event l'événement à notifier
     */
    public void notifierTousLesCanaux(NotificationEvent event) {
        // Code à faire
        for (IReservationObserver observer : getTousLesObservateurs()) {
            switch (event.getType()) {
                case "CREATED":
                    observer.onReservationCreated(event.getReservation());
                    break;
                case "UPDATED":
                    observer.onReservationUpdated(event.getReservation());
                    break;
                case "DELETED":
                    observer.onReservationDeleted(event.getReservation());
                    break;
            }
        }
    }

    /**
     * Classe interne pour encapsuler les événements de notification
     */
    public static class NotificationEvent {
        private final String type; // CREATED, UPDATED, DELETED
        private final esprit.tn.tpautoloc.domain.Reservation reservation;

        public NotificationEvent(String type, esprit.tn.tpautoloc.domain.Reservation reservation) {
            this.type = type;
            this.reservation = reservation;
        }

        public String getType() {
            return type;
        }

        public esprit.tn.tpautoloc.domain.Reservation getReservation() {
            return reservation;
        }
    }
}

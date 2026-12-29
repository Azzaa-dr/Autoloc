package esprit.tn.tpautoloc.service.observer;

import esprit.tn.tpautoloc.domain.Reservation;

/**
 * Observer Pattern - Interface pour observer les événements de réservation
 * Les observateurs reçoivent les notifications lors de changements de réservation
 */
public interface IReservationObserver {

    /**
     * Appelé quand une réservation est créée
     *
     * @param reservation la réservation créée
     */
    void onReservationCreated(Reservation reservation);

    /**
     * Appelé quand une réservation est modifiée
     *
     * @param reservation la réservation modifiée
     */
    void onReservationUpdated(Reservation reservation);

    /**
     * Appelé quand une réservation est supprimée
     *
     * @param reservation la réservation supprimée
     */
    void onReservationDeleted(Reservation reservation);

    /**
     * Retourne le type de notification (EMAIL, SMS, NOTIFICATION_PUSH, etc.)
     *
     * @return le type de canal
     */
    String getCanal();
}

package esprit.tn.tpautoloc.service.factory;

import org.springframework.stereotype.Component;
import esprit.tn.tpautoloc.service.strategy.ITarificationStrategy;
import esprit.tn.tpautoloc.service.strategy.TarifLongDureeStrategy;
import esprit.tn.tpautoloc.service.strategy.TarifWeekendStrategy;
import esprit.tn.tpautoloc.service.strategy.TarifStandardStrategy;
import esprit.tn.tpautoloc.domain.Reservation;
import lombok.AllArgsConstructor;
import java.util.Map;

/**
 * Factory Pattern - FACTORY METHOD
 * Sélectionne dynamiquement la stratégie de tarification adaptée à une réservation
 * (durée du séjour). Toutes les implémentations Spring de ITarificationStrategy
 * sont injectées automatiquement (Map<code, strategy>).
 */
@Component
@AllArgsConstructor
public class TarificationStrategyFactory {

    private final TarifLongDureeStrategy tarifLongDureeStrategy;
    private final TarifWeekendStrategy tarifWeekendStrategy;
    private final TarifStandardStrategy tarifStandardStrategy;

    /**
     * Détermine la stratégie de tarification en fonction de la réservation
     * Heuristique simple: durée du séjour
     *
     * @param reservation la réservation
     * @return la stratégie adaptée
     */
    public ITarificationStrategy resoudre(Reservation reservation) {
        // Code à faire
        if (reservation == null || 
            reservation.getDateDebut() == null || 
            reservation.getDateFin() == null) {
            return tarifStandardStrategy;
        }

        // Calculer la durée
        long jours = java.time.temporal.ChronoUnit.DAYS.between(
                reservation.getDateDebut(),
                reservation.getDateFin()
        );

        // Heuristique: > 7 jours = long terme
        if (jours > 7) {
            return tarifLongDureeStrategy;
        }
        
        // Heuristique: vérifier si c'est un week-end
        java.time.DayOfWeek jourDebut = reservation.getDateDebut().getDayOfWeek();
        if (jourDebut == java.time.DayOfWeek.FRIDAY || 
            jourDebut == java.time.DayOfWeek.SATURDAY ||
            jourDebut == java.time.DayOfWeek.SUNDAY) {
            return tarifWeekendStrategy;
        }

        // Par défaut: tarif standard
        return tarifStandardStrategy;
    }

    /**
     * Retourne la stratégie correspondant au code
     *
     * @param code le code de la stratégie
     * @return la stratégie ou null si non trouvée
     */
    public ITarificationStrategy getStrategy(String code) {
        // Code à faire
        if (code == null) {
            return tarifStandardStrategy;
        }

        switch (code) {
            case "LONGUE_DUREE":
                return tarifLongDureeStrategy;
            case "WEEKEND":
                return tarifWeekendStrategy;
            case "STANDARD":
            default:
                return tarifStandardStrategy;
        }
    }

    private boolean estWeekend(Reservation reservation) {
        // Code à faire
        return false;
    }
}

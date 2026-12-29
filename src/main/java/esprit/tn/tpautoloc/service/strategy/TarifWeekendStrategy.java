package esprit.tn.tpautoloc.service.strategy;

import org.springframework.stereotype.Component;
import esprit.tn.tpautoloc.domain.Vehicule;
import esprit.tn.tpautoloc.domain.Reservation;
import java.time.temporal.ChronoUnit;

/**
 * Strategy: Tarification pour les locations week-end
 * Prix majoré le week-end
 */
@Component
public class TarifWeekendStrategy implements ITarificationStrategy {

    private static final double MAJORATION_WEEKEND = 0.90; // +90% prix

    @Override
    public double calculerTarif(Vehicule vehicule, Reservation reservation) {
        // Code à faire - Calculer le prix week-end
        long nombreJours = ChronoUnit.DAYS.between(
                reservation.getDateDebut(),
                reservation.getDateFin()
        );

        // Prix de base du véhicule par jour
        double prixBase = vehicule.getPrixParJour() != null ? vehicule.getPrixParJour() : 100.0;

        // Appliquer la majoration week-end
        double tarifFinal = (prixBase * nombreJours) * 0.90; // +90%

        System.out.println("Tarification Week-end: " + tarifFinal + " (majoration 90%)");
        return tarifFinal;
    }

    @Override
    public String getCode() {
        return "WEEKEND";
    }
}

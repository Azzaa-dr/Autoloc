package esprit.tn.tpautoloc.service.strategy;

import org.springframework.stereotype.Component;
import esprit.tn.tpautoloc.domain.Vehicule;
import esprit.tn.tpautoloc.domain.Reservation;
import java.time.temporal.ChronoUnit;
import java.math.BigDecimal;

/**
 * Strategy: Tarification pour les locations longue durée (> 7 jours)
 * Réduction de fidélité appliquée
 */
@Component
public class TarifLongDureeStrategy implements ITarificationStrategy {

    private static final double REMISE_LONGUE_DUREE = 0.80; // 20% réduction

    @Override
    public double calculerTarif(Vehicule vehicule, Reservation reservation) {
        // Code à faire - Calculer le prix base
        // Calculer nombre de jours
        long nombreJours = ChronoUnit.DAYS.between(
                reservation.getDateDebut(),
                reservation.getDateFin()
        );

        // Prix de base du véhicule par jour
        double prixBase = vehicule.getPrixParJour() != null ? vehicule.getPrixParJour() : 100.0;

        // Appliquer la réduction longue durée
        double tarifFinal = (prixBase * nombreJours) * 0.80; // 20% réduction

        System.out.println("Tarification Long Durée: " + tarifFinal + " (réduction 20%)");
        return tarifFinal;
    }

    @Override
    public String getCode() {
        return "LONGUE_DUREE";
    }
}

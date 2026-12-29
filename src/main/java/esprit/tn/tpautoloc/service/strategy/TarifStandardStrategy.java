package esprit.tn.tpautoloc.service.strategy;

import org.springframework.stereotype.Component;
import esprit.tn.tpautoloc.domain.Vehicule;
import esprit.tn.tpautoloc.domain.Reservation;
import java.time.temporal.ChronoUnit;

/**
 * Strategy: Tarification standard (tarif normal)
 * Pas de réduction ni majoration
 */
@Component
public class TarifStandardStrategy implements ITarificationStrategy {

    @Override
    public double calculerTarif(Vehicule vehicule, Reservation reservation) {
        // Code à faire - Calculer le prix standard
        long nombreJours = ChronoUnit.DAYS.between(
                reservation.getDateDebut(),
                reservation.getDateFin()
        );

        // Prix de base du véhicule par jour
        double prixBase = vehicule.getPrixParJour() != null ? vehicule.getPrixParJour() : 100.0;

        // Tarif standard sans modification
        double tarifFinal = prixBase * nombreJours;

        System.out.println("Tarification Standard: " + tarifFinal);
        return tarifFinal;
    }

    @Override
    public String getCode() {
        return "STANDARD";
    }
}

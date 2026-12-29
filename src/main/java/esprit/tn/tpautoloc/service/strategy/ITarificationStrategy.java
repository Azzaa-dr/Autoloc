package esprit.tn.tpautoloc.service.strategy;

import esprit.tn.tpautoloc.domain.Vehicule;
import esprit.tn.tpautoloc.domain.Reservation;

/**
 * Strategy Pattern - Interface pour les stratégies de tarification
 * Permet de calculer le tarif selon différentes stratégies
 */
public interface ITarificationStrategy {

    /**
     * Calcule le tarif en fonction du véhicule et de la réservation
     *
     * @param vehicule le véhicule loué
     * @param reservation la réservation
     * @return le tarif calculé
     */
    double calculerTarif(Vehicule vehicule, Reservation reservation);

    /**
     * Retourne le code de la stratégie (identifiant unique)
     *
     * @return code de la stratégie
     */
    String getCode();
}

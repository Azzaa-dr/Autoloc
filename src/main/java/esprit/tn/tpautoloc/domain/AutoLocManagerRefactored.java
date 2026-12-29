package esprit.tn.tpautoloc.domain;

import esprit.tn.tpautoloc.service.factory.TarificationStrategyFactory;
import esprit.tn.tpautoloc.service.factory.NotificationFactory;
import esprit.tn.tpautoloc.service.factory.NotificationFactory.NotificationEvent;
import esprit.tn.tpautoloc.service.strategy.ITarificationStrategy;
import org.springframework.stereotype.Component;
import lombok.AllArgsConstructor;

/**
 * AutoLocManager REFACTORISÉ - Respecte SOLID et utilise GOF Patterns
 * 
 * Améliorations:
 * 1. Strategy Pattern: Délègue le calcul de tarification
 * 2. Factory Pattern: Crée dynamiquement les stratégies et observateurs
 * 3. Observer Pattern: Les notifications sont découplées
 * 4. Single Responsibility: Chaque classe a UNE seule responsabilité
 * 5. Open/Closed: Facile d'ajouter de nouvelles stratégies sans modifier ce code
 */
@Component
@AllArgsConstructor
public class AutoLocManagerRefactored {

    private final TarificationStrategyFactory tarificationStrategyFactory;
    private final NotificationFactory notificationFactory;

    /**
     * Gère la création d'une réservation de manière CLEAN
     * 
     * @param vehicule le véhicule loué
     * @param reservation la réservation
     * @param clientEmail l'email du client
     * @return le tarif calculé
     */
    public double traiterReservation(Vehicule vehicule, Reservation reservation, String clientEmail) {
        
        // 1. STRATEGY PATTERN: Calculer le tarif
        ITarificationStrategy strategy = tarificationStrategyFactory.resoudre(reservation);
        double tarif = strategy.calculerTarif(vehicule, reservation);
        System.out.println("✓ Tarif calculé: " + tarif + "€ avec stratégie: " + strategy.getCode());

        // 2. Créer le contrat (responsabilité métier)
        Contrat contrat = new Contrat();
        contrat.setDateDebut(reservation.getDateDebut());
        contrat.setDateFin(reservation.getDateFin());
        contrat.setMontantTotal(new java.math.BigDecimal(tarif));
        System.out.println("✓ Contrat créé");

        // 3. OBSERVER PATTERN: Notifier TOUS les canaux
        // Plus besoin d'appels explicites à envoyerEmail() et envoySMS()
        // Les observateurs s'enregistrent et reçoivent les notifications automatiquement
        NotificationEvent event = new NotificationEvent("CREATED", reservation);
        notificationFactory.notifierTousLesCanaux(event);

        return tarif;
    }

    /**
     * Exemple: Ajouter une nouvelle stratégie de tarification
     * SANS modifier ce code (Open/Closed Principle)
     * 
     * Il suffit de:
     * 1. Créer une nouvelle classe TarifVacancesStrategy implements ITarificationStrategy
     * 2. L'ajouter dans TarificationStrategyFactory
     * 3. Aucune modification ici!
     */
    public void exempleMaintenance() {
        System.out.println("\n=== EXEMPLE: Ajouter une nouvelle stratégie ===");
        System.out.println("Avant (PROBLÉMATIQUE):");
        System.out.println("  if (typeVehicule.equals(\"Vacances\")) { ... }");
        System.out.println("  ❌ Modifier la classe existante");
        System.out.println("  ❌ Risque de bugs");
        System.out.println("  ❌ Code difficile à tester");

        System.out.println("\nAprès (AVEC PATTERNS):");
        System.out.println("  1. Créer TarifVacancesStrategy.java");
        System.out.println("  2. Ajouter @Component et implements ITarificationStrategy");
        System.out.println("  3. C'est tout! ✓");
        System.out.println("  ✓ Aucune modification du code existant");
        System.out.println("  ✓ La factory sélectionne automatiquement");
        System.out.println("  ✓ Code testable et maintenable");
    }
}

package esprit.tn.tpautoloc.domain;

/**
 * CLASSE PROBLEMATIQUE - Violations de SOLID
 * Cette classe concentre trop de responsabilités
 */
public class AutoLocManager {

    public double calculerTarif(String typeVehicule, int nombreJours, String clientEmail) {
        double prix = 0;

        // Problème 1: Responsabilité 1 - Calcul du tarif
        if (typeVehicule.equals("LongDuree")) {
            prix = nombreJours * 120;
        } else if (typeVehicule.equals("Weekend")) {
            prix = nombreJours * 180;
        } else if (typeVehicule.equals("Standard")) {
            prix = nombreJours * 150;
        }

        System.out.println("Contrat créé");
        System.out.println("Prix total : " + prix);

        // Problème 2: Responsabilité 2 - Notification par email
        envoyerEmail(clientEmail);

        // Problème 3: Responsabilité 3 - Notification par SMS
        envoySMS("SMS envoyé à " + clientEmail);

        // Problème 4: Responsabilité 4 - Sauvegarde
        sauvegarderContrat();

        return prix;
    }

    private void envoyerEmail(String email) {
        System.out.println("Email envoyé à " + email);
    }

    private void envoySMS(String sms) {
        System.out.println("SMS envoyé à " + sms);
    }

    private void sauvegarderContrat() {
        System.out.println("Contrat sauvegardé");
    }
}

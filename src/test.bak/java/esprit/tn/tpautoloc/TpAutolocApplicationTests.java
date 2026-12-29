package esprit.tn.tpautoloc;

import esprit.tn.tpautoloc.domain.*;
import esprit.tn.tpautoloc.domain.enums.CategorieVehicule;
import esprit.tn.tpautoloc.domain.enums.ModePaiement;
import esprit.tn.tpautoloc.domain.enums.RoleEmploye;
import esprit.tn.tpautoloc.domain.enums.StatutReservation;
import esprit.tn.tpautoloc.domain.enums.StatutVehicule;
import esprit.tn.tpautoloc.repository.*;
import esprit.tn.tpautoloc.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class TpAutolocApplicationTests {

    @Autowired
    private IAgenceRepository agenceRepo;

    @Autowired
    private IClientRepository clientRepo;

    @Autowired
    private IContratRepository contratRepo;

    @Autowired
    private IEquipementRepository equipementRepo;

    @Autowired
    private IEmployeRepository employeRepo;

    @Autowired
    private IVehiculeRepository vehiculeRepo;

    @Autowired
    private IReservationRepository reservationRepo;

    @Autowired
    private IPaiementRepository paiementRepo;

    @Autowired
    private IMaintenanceRepository maintenanceRepo;

    @Autowired
    private IAgenceService agenceService;

    @Autowired
    private IEmployeService employeService;

    @Autowired
    private IVehiculeService vehiculeService;

    @Autowired
    private IEquipementService equipementService;

    @Autowired
    private IClientService clientService;

    @Autowired
    private IReservationService reservationService;

    @Autowired
    private IPaiementService paiementService;

    @Autowired
    private IMaintenanceService maintenanceService;

    @Autowired
    private IContratService contratService;

    @Test
    void contextLoads() {
    }

    // ==================== TESTS AGENCE SERVICE ====================
    @Test
    void testAgenceService() {
        System.out.println("\n========== TEST AGENCE SERVICE ==========");
        agenceRepo.deleteAll();
        
        Agence agence = new Agence();
        agence.setNom("Agence Tunis Centre");
        agence.setVille("Tunis");
        agence.setAdresse("Avenue Habib Bourguiba");
        agence.setTelephone("71234567");
        
        Agence agenceSaved = agenceService.create(agence);
        System.out.println("✓ Agence créée et enregistrée - ID: " + agenceSaved.getIdAgence());
        
        List<Agence> agences = agenceService.findAll();
        System.out.println("✓ Total agences: " + agences.size());
        
        Agence found = agenceService.findById(agenceSaved.getIdAgence());
        System.out.println("✓ Agence trouvée: " + found.getNom());
        
        long count = agenceRepo.count();
        System.out.println("✓ Nombre total: " + count);
        
        agenceService.deleteById(agenceSaved.getIdAgence());
        assertFalse(agenceRepo.existsById(agenceSaved.getIdAgence()));
        System.out.println("✓ Agence supprimée");
        System.out.println("========== FIN TEST AGENCE SERVICE ==========\n");
    }

    // ==================== TESTS EMPLOYE SERVICE ====================
    @Test
    void testEmployeService() {
        System.out.println("\n========== TEST EMPLOYE SERVICE ==========");
        employeRepo.deleteAll();
        agenceRepo.deleteAll();
        
        Agence agence = new Agence();
        agence.setNom("Agence Test");
        agence.setVille("Tunis");
        agence.setAdresse("Avenue Test");
        agence.setTelephone("71111111");
        Agence agenceSaved = agenceService.create(agence);
        
        Employe employe = new Employe();
        employe.setNom("Benslimene");
        employe.setPrenom("Yasmine");
        employe.setRole(RoleEmploye.AGENT);
        employe.setAgence(agenceSaved);
        
        Employe employeSaved = employeService.create(employe);
        System.out.println("✓ Employé créé - ID: " + employeSaved.getIdEmploye());
        
        List<Employe> employes = employeService.findAll();
        System.out.println("✓ Total employés: " + employes.size());
        
        Employe found = employeService.findById(employeSaved.getIdEmploye());
        System.out.println("✓ Employé trouvé: " + found.getNom());
        
        long count = employeRepo.count();
        System.out.println("✓ Nombre total: " + count);
        
        employeService.deleteById(employeSaved.getIdEmploye());
        assertFalse(employeRepo.existsById(employeSaved.getIdEmploye()));
        System.out.println("✓ Employé supprimé");
        System.out.println("========== FIN TEST EMPLOYE SERVICE ==========\n");
    }

    // ==================== TESTS VEHICULE SERVICE ====================
    @Test
    void testVehiculeService() {
        System.out.println("\n========== TEST VEHICULE SERVICE ==========");
        vehiculeRepo.deleteAll();
        agenceRepo.deleteAll();
        
        Agence agence = new Agence();
        agence.setNom("Agence Vehicles");
        agence.setVille("Tunis");
        agence.setAdresse("Rue Vehicles");
        agence.setTelephone("71222222");
        Agence agenceSaved = agenceService.create(agence);
        
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("123-TN-456");
        vehicule.setMarque("Toyota");
        vehicule.setModele("Corolla");
        vehicule.setTarifJournalier(new BigDecimal("50.0"));
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setAgence(agenceSaved);
        
        Vehicule vehiculeSaved = vehiculeService.create(vehicule);
        System.out.println("✓ Véhicule créé - ID: " + vehiculeSaved.getIdVehicule());
        
        List<Vehicule> vehicules = vehiculeService.findAll();
        System.out.println("✓ Total véhicules: " + vehicules.size());
        
        Vehicule found = vehiculeService.findById(vehiculeSaved.getIdVehicule());
        System.out.println("✓ Véhicule trouvé: " + found.getMarque());
        
        long count = vehiculeRepo.count();
        System.out.println("✓ Nombre total: " + count);
        
        vehiculeService.deleteById(vehiculeSaved.getIdVehicule());
        assertFalse(vehiculeRepo.existsById(vehiculeSaved.getIdVehicule()));
        System.out.println("✓ Véhicule supprimé");
        System.out.println("========== FIN TEST VEHICULE SERVICE ==========\n");
    }

    // ==================== TESTS EQUIPEMENT SERVICE ====================
    @Test
    void testEquipementService() {
        System.out.println("\n========== TEST EQUIPEMENT SERVICE ==========");
        equipementRepo.deleteAll();
        
        Equipement equipement = new Equipement();
        equipement.setLibelle("Climatisation");
        
        Equipement equipementSaved = equipementService.create(equipement);
        System.out.println("✓ Équipement créé - ID: " + equipementSaved.getIdEquipement());
        
        List<Equipement> equipements = equipementService.findAll();
        System.out.println("✓ Total équipements: " + equipements.size());
        
        Equipement found = equipementService.findById(equipementSaved.getIdEquipement());
        System.out.println("✓ Équipement trouvé: " + found.getLibelle());
        
        long count = equipementRepo.count();
        System.out.println("✓ Nombre total: " + count);
        
        equipementService.deleteById(equipementSaved.getIdEquipement());
        assertFalse(equipementRepo.existsById(equipementSaved.getIdEquipement()));
        System.out.println("✓ Équipement supprimé");
        System.out.println("========== FIN TEST EQUIPEMENT SERVICE ==========\n");
    }

    // ==================== TESTS CLIENT SERVICE ====================
    @Test
    void testClientService() {
        System.out.println("\n========== TEST CLIENT SERVICE ==========");
        clientRepo.deleteAll();
        
        Client client = new Client();
        client.setNom("Dupont");
        client.setPrenom("Jean");
        client.setEmail("jean.dupont@email.com");
        client.setNumTelephone("21612345678");
        client.setAdresse("Tunis");
        
        Client clientSaved = clientService.create(client);
        System.out.println("✓ Client créé - ID: " + clientSaved.getIdClient());
        
        List<Client> clients = clientService.findAll();
        System.out.println("✓ Total clients: " + clients.size());
        
        Client found = clientService.findById(clientSaved.getIdClient());
        System.out.println("✓ Client trouvé: " + found.getNom());
        
        long count = clientRepo.count();
        System.out.println("✓ Nombre total: " + count);
        
        clientService.deleteById(clientSaved.getIdClient());
        assertFalse(clientRepo.existsById(clientSaved.getIdClient()));
        System.out.println("✓ Client supprimé");
        System.out.println("========== FIN TEST CLIENT SERVICE ==========\n");
    }

    // ==================== TESTS RESERVATION SERVICE ====================
    @Test
    void testReservationService() {
        System.out.println("\n========== TEST RESERVATION SERVICE ==========");
        reservationRepo.deleteAll();
        clientRepo.deleteAll();
        vehiculeRepo.deleteAll();
        agenceRepo.deleteAll();
        
        Agence agence = new Agence();
        agence.setNom("Agence Res");
        agence.setVille("Tunis");
        agence.setAdresse("Rue Res");
        agence.setTelephone("71333333");
        Agence agenceSaved = agenceService.create(agence);
        
        Client client = new Client();
        client.setNom("Dubois");
        client.setPrenom("Pierre");
        client.setEmail("pierre.dubois@email.com");
        client.setNumTelephone("21612345999");
        client.setAdresse("Tunis");
        Client clientSaved = clientService.create(client);
        
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("555-TN-666");
        vehicule.setMarque("Ford");
        vehicule.setModele("Focus");
        vehicule.setTarifJournalier(new BigDecimal("45.0"));
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setAgence(agenceSaved);
        Vehicule vehiculeSaved = vehiculeService.create(vehicule);
        
        Reservation reservation = new Reservation();
        reservation.setClient(clientSaved);
        reservation.setVehicule(vehiculeSaved);
        reservation.setDateDebut(LocalDate.now());
        reservation.setDateFin(LocalDate.now().plusDays(3));
        
        Reservation reservationSaved = reservationService.create(reservation);
        System.out.println("✓ Réservation créée - ID: " + reservationSaved.getIdReservation());
        
        List<Reservation> reservations = reservationService.findAll();
        System.out.println("✓ Total réservations: " + reservations.size());
        
        Reservation found = reservationService.findById(reservationSaved.getIdReservation());
        System.out.println("✓ Réservation trouvée - DateDebut: " + found.getDateDebut());
        
        long count = reservationRepo.count();
        System.out.println("✓ Nombre total: " + count);
        
        reservationService.deleteById(reservationSaved.getIdReservation());
        assertFalse(reservationRepo.existsById(reservationSaved.getIdReservation()));
        System.out.println("✓ Réservation supprimée");
        System.out.println("========== FIN TEST RESERVATION SERVICE ==========\n");
    }

    // ==================== TESTS CONTRAT SERVICE ====================
    @Test
    void testContratService() {
        System.out.println("\n========== TEST CONTRAT SERVICE ==========");
        contratRepo.deleteAll();
        clientRepo.deleteAll();
        
        Client client = new Client();
        client.setNom("Bernard");
        client.setPrenom("Sophie");
        client.setEmail("sophie.bernard@email.com");
        client.setNumTelephone("21612345555");
        client.setAdresse("Sfax");
        Client clientSaved = clientService.create(client);
        
        Contrat contrat = new Contrat();
        contrat.setClient(clientSaved);
        contrat.setDateSignature(LocalDate.now());
        contrat.setDateDebut(LocalDate.now());
        contrat.setDateFin(LocalDate.now().plusDays(30));
        contrat.setMontantTotal(new BigDecimal("1500.0"));
        contrat.setDescription("Contrat de location longue durée");
        
        Contrat contratSaved = contratService.create(contrat);
        System.out.println("✓ Contrat créé - ID: " + contratSaved.getIdContrat());
        
        List<Contrat> contrats = contratService.findAll();
        System.out.println("✓ Total contrats: " + contrats.size());
        
        Contrat found = contratService.findById(contratSaved.getIdContrat());
        System.out.println("✓ Contrat trouvé - Montant: " + found.getMontantTotal());
        
        long count = contratRepo.count();
        System.out.println("✓ Nombre total: " + count);
        
        contratService.deleteById(contratSaved.getIdContrat());
        assertFalse(contratRepo.existsById(contratSaved.getIdContrat()));
        System.out.println("✓ Contrat supprimé");
        System.out.println("========== FIN TEST CONTRAT SERVICE ==========\n");
    }

    // ==================== TESTS PAIEMENT SERVICE ====================
    @Test
    void testPaiementService() {
        System.out.println("\n========== TEST PAIEMENT SERVICE ==========");
        paiementRepo.deleteAll();
        contratRepo.deleteAll();
        clientRepo.deleteAll();
        
        Client client = new Client();
        client.setNom("Moreau");
        client.setPrenom("Isabelle");
        client.setEmail("isabelle.moreau@email.com");
        client.setNumTelephone("21612345777");
        client.setAdresse("Tunis");
        Client clientSaved = clientService.create(client);
        
        Contrat contrat = new Contrat();
        contrat.setClient(clientSaved);
        contrat.setDateSignature(LocalDate.now());
        contrat.setDateDebut(LocalDate.now());
        contrat.setDateFin(LocalDate.now().plusDays(15));
        contrat.setMontantTotal(new BigDecimal("750.0"));
        contrat.setDescription("Contrat avec paiements");
        Contrat contratSaved = contratService.create(contrat);
        
        Paiement paiement = new Paiement();
        paiement.setContrat(contratSaved);
        paiement.setMontant(new BigDecimal("750.0"));
        paiement.setDatePaiement(LocalDate.now());
        paiement.setModePaiement(ModePaiement.CARTE);
        paiementRepo.save(paiement);
        System.out.println("✓ Paiement créé - Montant: " + paiement.getMontant());
        
        List<Paiement> paiements = paiementService.findAll();
        System.out.println("✓ Total paiements: " + paiements.size());
        
        Paiement found = paiementService.findById(paiement.getIdPaiement());
        System.out.println("✓ Paiement trouvé - Montant: " + found.getMontant());
        
        long count = paiementRepo.count();
        System.out.println("✓ Nombre total: " + count);
        
        System.out.println("✓ Paiements: Service lecture seule (gestion par Contrat)");
        System.out.println("========== FIN TEST PAIEMENT SERVICE ==========\n");
    }

    // ==================== TESTS MAINTENANCE SERVICE ====================
    @Test
    void testMaintenanceService() {
        System.out.println("\n========== TEST MAINTENANCE SERVICE ==========");
        maintenanceRepo.deleteAll();
        vehiculeRepo.deleteAll();
        agenceRepo.deleteAll();
        
        Agence agence = new Agence();
        agence.setNom("Agence Maintenance");
        agence.setVille("Tunis");
        agence.setAdresse("Rue Maintenance");
        agence.setTelephone("71444444");
        Agence agenceSaved = agenceService.create(agence);
        
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("777-TN-888");
        vehicule.setMarque("BMW");
        vehicule.setModele("X5");
        vehicule.setTarifJournalier(new BigDecimal("80.0"));
        vehicule.setStatut(StatutVehicule.MAINTENANCE);
        vehicule.setCategorie(CategorieVehicule.SUV);
        vehicule.setAgence(agenceSaved);
        Vehicule vehiculeSaved = vehiculeService.create(vehicule);
        
        Maintenance maintenance = new Maintenance();
        maintenance.setVehicule(vehiculeSaved);
        maintenance.setDateDebut(LocalDate.now());
        maintenance.setDateFin(LocalDate.now().plusDays(2));
        maintenance.setDescription("Révision moteur et vidange");
        
        Maintenance maintenanceSaved = maintenanceService.create(maintenance);
        System.out.println("✓ Maintenance créée - ID: " + maintenanceSaved.getIdMaintenance());
        
        List<Maintenance> maintenances = maintenanceService.findAll();
        System.out.println("✓ Total maintenances: " + maintenances.size());
        
        Maintenance found = maintenanceService.findById(maintenanceSaved.getIdMaintenance());
        System.out.println("✓ Maintenance trouvée - Description: " + found.getDescription());
        
        long count = maintenanceRepo.count();
        System.out.println("✓ Nombre total: " + count);
        
        maintenanceService.deleteById(maintenanceSaved.getIdMaintenance());
        assertFalse(maintenanceRepo.existsById(maintenanceSaved.getIdMaintenance()));
        System.out.println("✓ Maintenance supprimée");
        System.out.println("========== FIN TEST MAINTENANCE SERVICE ==========\n");
    }
}

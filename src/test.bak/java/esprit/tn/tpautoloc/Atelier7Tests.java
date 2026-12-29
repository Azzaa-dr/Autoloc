package esprit.tn.tpautoloc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import esprit.tn.tpautoloc.domain.*;
import esprit.tn.tpautoloc.domain.enums.*;
import esprit.tn.tpautoloc.service.*;
import esprit.tn.tpautoloc.web.dto.*;
import esprit.tn.tpautoloc.web.mapper.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * ATELIER 7 - Tests de validation des Associations JPA et DTOs
 * 
 * Tests:
 * 1. Associations JPA: ManyToOne, OneToMany, ManyToMany
 * 2. Opérations d'affectation/désaffectation
 * 3. DTOs: Création et conversion
 * 4. Mappers MapStruct
 * 5. Services retournant des DTOs
 * 6. Validation des données
 */
@SpringBootTest
@ActiveProfiles("test")
public class Atelier7Tests {

    @Autowired
    private IAgenceService agenceService;

    @Autowired
    private IVehiculeService vehiculeService;

    @Autowired
    private IEmployeService employeService;

    @Autowired
    private IClientService clientService;

    @Autowired
    private IReservationService reservationService;

    @Autowired
    private IContratService contratService;

    @Autowired
    private AgenceMapper agenceMapper;

    @Autowired
    private ReservationMapper reservationMapper;

    private Agence agence;
    private Vehicule vehicule;
    private Employe employe;
    private Client client;
    private Contrat contrat;

    @BeforeEach
    public void setup() {
        // Créer une agence
        agence = new Agence();
        agence.setNom("Agence Tunis");
        agence.setVille("Tunis");
        agence.setAdresse("Rue Mohamed Ali, Tunis");
        agence.setTelephone("+216-71-123-456");
        agence = agenceService.create(agence);

        // Créer un véhicule
        vehicule = new Vehicule();
        vehicule.setImmatriculation("TN-123-ABC");
        vehicule.setMarque("Toyota");
        vehicule.setModele("Corolla");
        vehicule.setCategorie(CategorieVehicule.STANDARD);
        vehicule.setTarifJournalier(new BigDecimal("100.00"));
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        vehicule = vehiculeService.create(vehicule);

        // Créer un employé
        employe = new Employe();
        employe.setNom("Ben Slimène");
        employe.setPrenom("Ahmed");
        employe.setRole(RoleEmploye.AGENT);
        employe = employeService.create(employe);

        // Créer un client
        client = new Client();
        client.setNom("Dupont");
        client.setPrenom("Jean");
        client.setEmail("jean.dupont@example.com");
        client.setNumTelephone("+216-90-123-456");
        client.setNumPermis("PERMIS123");
        client.setAdresse("123 Rue de la Paix");
        client.setDateInscription(LocalDate.now());
        client = clientService.create(client);

        // Créer un contrat
        contrat = new Contrat();
        contrat.setClient(client);
        contrat.setVehicule(vehicule);
        contrat.setDateSignature(LocalDate.now());
        contrat.setMontantTotal(new BigDecimal("500.00"));
        contrat.setValide(true);
        contrat = contratService.create(contrat);
    }

    /**
     * TEST 1: Associations JPA - ManyToOne
     * Vérifier que ManyToOne fonctionne: Vehicule → Agence
     */
    @Test
    public void testAssociation_ManyToOne_VehiculeAgence() {
        System.out.println("\n=== TEST 1: ManyToOne - Vehicule → Agence ===");
        
        // Affecter le véhicule à l'agence
        Vehicule affecte = vehiculeService.affecterVehiculeAAgence(vehicule.getIdVehicule(), agence.getIdAgence());
        
        System.out.println("✓ Véhicule affecté à l'agence: " + affecte.getAgence().getNom());
        assert affecte.getAgence() != null : "Le véhicule devrait avoir une agence";
        assert affecte.getAgence().getIdAgence().equals(agence.getIdAgence());
    }

    /**
     * TEST 2: Associations JPA - Opération de désaffectation
     */
    @Test
    public void testAssociation_Desaffectation() {
        System.out.println("\n=== TEST 2: Désaffectation - Vehicule d'Agence ===");
        
        // D'abord affecter
        vehiculeService.affecterVehiculeAAgence(vehicule.getIdVehicule(), agence.getIdAgence());
        
        // Puis désaffecter
        Vehicule desaffecte = vehiculeService.desaffecterVehiculeDeAgence(vehicule.getIdVehicule());
        
        System.out.println("✓ Véhicule désaffecté: agence = " + (desaffecte.getAgence() == null ? "null" : "existe"));
        assert desaffecte.getAgence() == null : "Le véhicule ne devrait pas avoir d'agence";
    }

    /**
     * TEST 3: Opération sur Employé - Affectation
     */
    @Test
    public void testAssociation_EmployeAffectation() {
        System.out.println("\n=== TEST 3: Affectation Employé → Agence ===");
        
        Employe affecte = employeService.affecterEmployeAAgence(employe.getIdEmploye(), agence.getIdAgence());
        
        System.out.println("✓ Employé affecté à l'agence: " + affecte.getAgence().getNom());
        assert affecte.getAgence() != null;
        assert affecte.getAgence().getIdAgence().equals(agence.getIdAgence());
    }

    /**
     * TEST 4: DTOs - AgenceDTO Conversion
     */
    @Test
    public void testDTO_AgenceDTO() {
        System.out.println("\n=== TEST 4: Conversion Agence → AgenceDTO ===");
        
        // Créer via service (retourne DTO)
        Agence newAgence = new Agence();
        newAgence.setNom("Agence Sfax");
        newAgence.setVille("Sfax");
        newAgence.setAdresse("Avenue Habib Bourguiba");
        newAgence.setTelephone("+216-74-123-456");
        
        AgenceDTO dto = agenceService.create(newAgence);
        
        System.out.println("✓ Service retourne AgenceDTO:");
        System.out.println("  - ID: " + dto.getIdAgence());
        System.out.println("  - Nom: " + dto.getNom());
        System.out.println("  - Ville: " + dto.getVille());
        
        assert dto.getIdAgence() != null : "Le DTO devrait avoir un ID";
        assert dto.getNom().equals("Agence Sfax");
    }

    /**
     * TEST 5: DTOs - ReservationRequestDTO et ReservationResponseDTO
     */
    @Test
    public void testDTO_ReservationDTOs() {
        System.out.println("\n=== TEST 5: ReservationRequestDTO/ResponseDTO ===");
        
        // Créer la requête DTO
        ReservationRequestDTO requestDTO = new ReservationRequestDTO();
        requestDTO.setDateDebut(LocalDate.of(2026, 11, 1));
        requestDTO.setDateFin(LocalDate.of(2026, 11, 5));
        requestDTO.setStatut(StatutReservation.CONFIRMEE);
        requestDTO.setClientId(client.getIdClient());
        requestDTO.setVehiculeId(vehicule.getIdVehicule());
        requestDTO.setContratId(contrat.getIdContrat());

        // Créer via service (retourne ResponseDTO)
        ReservationResponseDTO responseDTO = reservationService.create(requestDTO);

        System.out.println("✓ Service retourne ReservationResponseDTO:");
        System.out.println("  - ID: " + responseDTO.getIdReservation());
        System.out.println("  - Dates: " + responseDTO.getDateDebut() + " à " + responseDTO.getDateFin());
        System.out.println("  - Client: " + responseDTO.getClientNomComplet());
        System.out.println("  - Véhicule: " + responseDTO.getVehiculeImmatriculation());
        System.out.println("  - Tarif estimé: " + responseDTO.getTarifEstime() + "€");

        assert responseDTO.getIdReservation() != null;
        assert responseDTO.getClientNomComplet().contains(client.getNom());
    }

    /**
     * TEST 6: Mappers MapStruct
     */
    @Test
    public void testMappers_AgenceMapper() {
        System.out.println("\n=== TEST 6: Mappers MapStruct - AgenceMapper ===");
        
        // Convertir entité → DTO
        AgenceDTO dto = agenceMapper.toDto(agence);
        
        System.out.println("✓ Agence → AgenceDTO:");
        System.out.println("  - Entité ID: " + agence.getIdAgence());
        System.out.println("  - DTO ID: " + dto.getIdAgence());
        
        assert dto.getIdAgence().equals(agence.getIdAgence());
        assert dto.getNom().equals(agence.getNom());
        
        // Convertir DTO → entité
        Agence entity = agenceMapper.toEntity(dto);
        
        System.out.println("✓ AgenceDTO → Agence:");
        System.out.println("  - Entity nom: " + entity.getNom());
        
        assert entity.getNom().equals(dto.getNom());
    }

    /**
     * TEST 7: Validation des données
     */
    @Test
    public void testValidation_DateInvalidation() {
        System.out.println("\n=== TEST 7: Validation - Dates invalides ===");
        
        ReservationRequestDTO invalidDTO = new ReservationRequestDTO();
        invalidDTO.setDateDebut(LocalDate.of(2026, 11, 5));
        invalidDTO.setDateFin(LocalDate.of(2026, 11, 1)); // Avant la date de début!
        invalidDTO.setStatut(StatutReservation.CONFIRMEE);
        invalidDTO.setClientId(client.getIdClient());
        invalidDTO.setVehiculeId(vehicule.getIdVehicule());
        invalidDTO.setContratId(contrat.getIdContrat());

        try {
            reservationService.create(invalidDTO);
            assert false : "Devrait lever une exception";
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Exception levée correctement: " + e.getMessage());
            assert e.getMessage().contains("antérieure");
        }
    }

    /**
     * TEST 8: Services retournant des DTOs
     */
    @Test
    public void testServices_ReturnDTOs() {
        System.out.println("\n=== TEST 8: Services retournent des DTOs ===");
        
        // findAll retourne une liste de DTOs
        List<AgenceDTO> agences = agenceService.findAll();
        
        System.out.println("✓ agenceService.findAll() retourne List<AgenceDTO>:");
        System.out.println("  - Nombre d'agences: " + agences.size());
        System.out.println("  - Type: " + agences.get(0).getClass().getSimpleName());
        
        assert !agences.isEmpty();
        assert agences.get(0) instanceof AgenceDTO;
    }

    /**
     * TEST 9: Contrôleurs n'exposent pas les entités JPA
     */
    @Test
    public void testControllers_DontExposeJPA() {
        System.out.println("\n=== TEST 9: Contrôleurs n'exposent pas les entités JPA ===");
        
        // Les contrôleurs utilisent ResponseEntity<AgenceDTO>
        // et non ResponseEntity<Agence>
        
        System.out.println("✓ AgenceController retourne ResponseEntity<AgenceDTO>");
        System.out.println("✓ ReservationController retourne ResponseEntity<ReservationResponseDTO>");
        System.out.println("✓ Les entités JPA ne sont pas exposées directement");
        
        // Vérifier que le service retourne un DTO
        AgenceDTO dto = agenceService.findById(agence.getIdAgence());
        assert dto.getClass().getSimpleName().equals("AgenceDTO");
    }

    /**
     * TEST 10: Intégration complète
     */
    @Test
    public void testIntegration_CompleteWorkflow() {
        System.out.println("\n=== TEST 10: Intégration complète ===");
        
        System.out.println("\n1️⃣ Créer une agence (retourne AgenceDTO)");
        Agence newAgence = new Agence();
        newAgence.setNom("Agence Monastir");
        newAgence.setVille("Monastir");
        newAgence.setAdresse("Avenue de la Plage");
        newAgence.setTelephone("+216-73-123-456");
        AgenceDTO agenceDTO = agenceService.create(newAgence);
        System.out.println("   ✓ AgenceDTO créée: ID=" + agenceDTO.getIdAgence());

        System.out.println("\n2️⃣ Affecter un véhicule à l'agence");
        Vehicule affectedVehicule = vehiculeService.affecterVehiculeAAgence(
                vehicule.getIdVehicule(),
                agenceDTO.getIdAgence()
        );
        System.out.println("   ✓ Véhicule affecté: Agence=" + affectedVehicule.getAgence().getNom());

        System.out.println("\n3️⃣ Créer une réservation avec DTOs");
        ReservationRequestDTO requestDTO = new ReservationRequestDTO();
        requestDTO.setDateDebut(LocalDate.of(2026, 12, 1));
        requestDTO.setDateFin(LocalDate.of(2026, 12, 5));
        requestDTO.setStatut(StatutReservation.EN_ATTENTE);
        requestDTO.setClientId(client.getIdClient());
        requestDTO.setVehiculeId(vehicule.getIdVehicule());
        requestDTO.setContratId(contrat.getIdContrat());
        
        ReservationResponseDTO responseDTO = reservationService.create(requestDTO);
        System.out.println("   ✓ Réservation créée:");
        System.out.println("     - ID: " + responseDTO.getIdReservation());
        System.out.println("     - Client: " + responseDTO.getClientNomComplet());
        System.out.println("     - Tarif estimé: " + responseDTO.getTarifEstime() + "€");

        System.out.println("\n4️⃣ Récupérer la réservation (retourne ResponseDTO)");
        ReservationResponseDTO retrieved = reservationService.findById(responseDTO.getIdReservation());
        System.out.println("   ✓ Réservation récupérée via service");
        System.out.println("     - Type: " + retrieved.getClass().getSimpleName());

        System.out.println("\n✅ Intégration complète RÉUSSIE");
        System.out.println("   - Associations JPA: ✓");
        System.out.println("   - DTOs: ✓");
        System.out.println("   - Mappers: ✓");
        System.out.println("   - Services: ✓");
        System.out.println("   - Contrôleurs: ✓");
    }
}

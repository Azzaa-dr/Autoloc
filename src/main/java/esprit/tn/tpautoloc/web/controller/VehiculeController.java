package esprit.tn.tpautoloc.web.controller;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import esprit.tn.tpautoloc.web.dto.VehiculeDTO;
import esprit.tn.tpautoloc.service.IVehiculeService;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(
        name = "Vehicules",
        description = "Gestion des véhicules de location"
)
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    @Operation(summary = "Lister tous les véhicules")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des véhicules récupérée"
    )
    public ResponseEntity<List<VehiculeDTO>> findAll() {
        return ResponseEntity.ok(vehiculeService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule par ID")
    @ApiResponse(
            responseCode = "200",
            description = "Véhicule trouvé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Véhicule introuvable"
    )
    public ResponseEntity<VehiculeDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(vehiculeService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Ajouter un véhicule")
    @ApiResponse(
            responseCode = "201",
            description = "Véhicule créé"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    public ResponseEntity<VehiculeDTO> create(@Valid @RequestBody VehiculeDTO vehiculeDTO) {
        VehiculeDTO created = vehiculeService.create(vehiculeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(
            responseCode = "200",
            description = "Véhicule modifié"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Véhicule introuvable"
    )
    public ResponseEntity<VehiculeDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody VehiculeDTO vehiculeDTO) {
        return ResponseEntity.ok(vehiculeService.update(id, vehiculeDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule")
    @ApiResponse(
            responseCode = "204",
            description = "Véhicule supprimé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Véhicule introuvable"
    )
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 1.2 Affecter un véhicule à une agence
     */
    @PutMapping("/{vehiculeId}/affecter-agence/{agenceId}")
    @Operation(summary = "Affecter un véhicule à une agence")
    @ApiResponse(
            responseCode = "200",
            description = "Véhicule affecté à l'agence"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Véhicule ou Agence introuvable"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Le véhicule est déjà affecté à cette agence"
    )
    public ResponseEntity<VehiculeDTO> affecterVehiculeAAgence(
            @PathVariable Long vehiculeId,
            @PathVariable Long agenceId) {
        return ResponseEntity.ok(vehiculeService.affecterVehiculeAAgence(vehiculeId, agenceId));
    }

    /**
     * 1.3 Désaffecter un véhicule d'une agence
     */
    @PutMapping("/{vehiculeId}/desaffecter-agence")
    @Operation(summary = "Désaffecter un véhicule d'une agence")
    @ApiResponse(
            responseCode = "200",
            description = "Véhicule désaffecté"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Véhicule introuvable"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Le véhicule n'est pas affecté à une agence"
    )
    public ResponseEntity<VehiculeDTO> desaffecterVehiculeDeAgence(
            @PathVariable Long vehiculeId) {
        return ResponseEntity.ok(vehiculeService.desaffecterVehiculeDeAgence(vehiculeId));
    }

    // ====== RECHERCHE 1.1 : Endpoints pour les requêtes avancées ======

    /**
     * 1.1 Véhicules d'une agence située dans une ville donnée
     */
    @GetMapping("/ville")
    @Operation(summary = "Trouver les véhicules d'une agence dans une ville")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des véhicules trouvés"
    )
    public ResponseEntity<List<VehiculeDTO>> findByAgenceVille(
            @RequestParam String ville) {
        return ResponseEntity.ok(vehiculeService.findByAgenceVille(ville));
    }

    /**
     * 1.1 Véhicules d'un statut donné dans une agence donnée
     */
    @GetMapping("/statut/{statut}/agence/{agenceId}")
    @Operation(summary = "Trouver les véhicules par statut et agence")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des véhicules trouvés"
    )
    public ResponseEntity<List<VehiculeDTO>> findByStatutAndAgenceId(
            @PathVariable esprit.tn.tpautoloc.domain.enums.StatutVehicule statut,
            @PathVariable Long agenceId) {
        return ResponseEntity.ok(vehiculeService.findByStatutAndAgenceId(statut, agenceId));
    }

    /**
     * 1.1 Véhicules d'une ville et d'une catégorie données
     */
    @GetMapping("/ville/{ville}/categorie/{categorie}")
    @Operation(summary = "Trouver les véhicules par ville et catégorie")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des véhicules trouvés"
    )
    public ResponseEntity<List<VehiculeDTO>> findByAgenceVilleAndCategorie(
            @PathVariable String ville,
            @PathVariable esprit.tn.tpautoloc.domain.enums.CategorieVehicule categorie) {
        return ResponseEntity.ok(vehiculeService.findByAgenceVilleAndCategorie(ville, categorie));
    }

    /**
     * 1.1 Vérifier le statut d'un véhicule identifié
     */
    @GetMapping("/{vehiculeId}/exists-with-statut/{statut}")
    @Operation(summary = "Vérifier l'existence d'un véhicule avec un statut donné")
    @ApiResponse(
            responseCode = "200",
            description = "Résultat de la vérification"
    )
    public ResponseEntity<Boolean> existsByIdAndStatut(
            @PathVariable Long vehiculeId,
            @PathVariable esprit.tn.tpautoloc.domain.enums.StatutVehicule statut) {
        return ResponseEntity.ok(vehiculeService.existsByIdAndStatut(vehiculeId, statut));
    }

    /**
     * 1.1 Compter les véhicules par statut
     */
    @GetMapping("/count/statut/{statut}")
    @Operation(summary = "Compter les véhicules par statut")
    @ApiResponse(
            responseCode = "200",
            description = "Nombre de véhicules"
    )
    public ResponseEntity<Long> countByStatut(
            @PathVariable esprit.tn.tpautoloc.domain.enums.StatutVehicule statut) {
        return ResponseEntity.ok(vehiculeService.countByStatut(statut));
    }

    /**
     * 1.1 Véhicules dont le tarif est inférieur à une valeur
     */
    @GetMapping("/tarif/less-than/{tarif}")
    @Operation(summary = "Trouver les véhicules avec tarif inférieur")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des véhicules trouvés"
    )
    public ResponseEntity<List<VehiculeDTO>> findByTarifJournalierLessThan(
            @PathVariable java.math.BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.findByTarifJournalierLessThan(tarif));
    }

    /**
     * 1.1 Véhicules dont le tarif est supérieur à une valeur
     */
    @GetMapping("/tarif/greater-than/{tarif}")
    @Operation(summary = "Trouver les véhicules avec tarif supérieur")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des véhicules trouvés"
    )
    public ResponseEntity<List<VehiculeDTO>> findByTarifJournalierGreaterThan(
            @PathVariable java.math.BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.findByTarifJournalierGreaterThan(tarif));
    }

    /**
     * 1.1 Trier les véhicules par tarif journalier croissant
     */
    @GetMapping("/sorted-by-tarif")
    @Operation(summary = "Lister les véhicules triés par tarif croissant")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des véhicules triés"
    )
    public ResponseEntity<List<VehiculeDTO>> findAllByOrderByTarifJournalierAsc() {
        return ResponseEntity.ok(vehiculeService.findAllByOrderByTarifJournalierAsc());
    }

    /**
     * Atelier 8 - Partie I : véhicules d'un statut donné avec pagination
     */
    @GetMapping("/statut")
    @Operation(summary = "Trouver les véhicules par statut (paginé)")
    @ApiResponse(
            responseCode = "200",
            description = "Page de véhicules"
    )
    public ResponseEntity<Page<VehiculeDTO>> findByStatut(
            @RequestParam esprit.tn.tpautoloc.domain.enums.StatutVehicule statut,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<VehiculeDTO> vehicules = vehiculeService.findByStatut(
                statut, PageRequest.of(page, size));
        return ResponseEntity.ok(vehicules);
    }

    /**
     * Atelier 8 - Partie II - Exercice 7.1 : véhicules disponibles (JPQL)
     */
    @GetMapping("/disponibles")
    @Operation(summary = "Rechercher les véhicules disponibles par ville, catégorie et période")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules disponibles")
    public ResponseEntity<List<VehiculeDTO>> rechercherDisponibles(
            @RequestParam String ville,
            @RequestParam esprit.tn.tpautoloc.domain.enums.CategorieVehicule categorie,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return ResponseEntity.ok(vehiculeService.rechercherVehiculesDisponibles(
                ville, categorie, dateDebut, dateFin));
    }

    /**
     * Atelier 8 - Partie II - Exercice 7.2 : véhicules à libérer (JPQL)
     */
    @GetMapping("/a-liberer")
    @Operation(summary = "Trouver les véhicules dont la réservation est terminée")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules à libérer")
    public ResponseEntity<List<VehiculeDTO>> trouverVehiculesAReleaser(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate aujourdhui) {
        return ResponseEntity.ok(vehiculeService.trouverVehiculesAReleaser(aujourdhui));
    }
}

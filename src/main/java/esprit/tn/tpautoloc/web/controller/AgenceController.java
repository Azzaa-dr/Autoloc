package esprit.tn.tpautoloc.web.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import esprit.tn.tpautoloc.service.IAgenceService;
import esprit.tn.tpautoloc.web.dto.AgenceDTO;

/**
 * AgenceController - REST Controller pour gérer les agences
 * PARTIE 5: Validation des données avec @Valid
 */
@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
@Tag(
        name = "Agences",
        description = "Gestion des agences AutoLoc"
)
public class AgenceController {

    private final IAgenceService agenceService;

    @GetMapping
    @Operation(summary = "Lister toutes les agences")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des agences récupérée"
    )
    public ResponseEntity<List<AgenceDTO>> findAll() {
        return ResponseEntity.ok(agenceService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une agence par ID")
    @ApiResponse(
            responseCode = "200",
            description = "Agence trouvée"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Agence introuvable"
    )
    public ResponseEntity<AgenceDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(agenceService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer une agence")
    @ApiResponse(
            responseCode = "201",
            description = "Agence créée"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    public ResponseEntity<AgenceDTO> create(@Valid @RequestBody AgenceDTO agenceDTO) {
        AgenceDTO created = agenceService.create(agenceDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une agence")
    @ApiResponse(
            responseCode = "200",
            description = "Agence modifiée"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Agence introuvable"
    )
    public ResponseEntity<AgenceDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody AgenceDTO agenceDTO) {
        return ResponseEntity.ok(agenceService.update(id, agenceDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une agence")
    @ApiResponse(
            responseCode = "204",
            description = "Agence supprimée"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Agence introuvable"
    )
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        agenceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/desaffecter")
    @Operation(summary = "Désaffecter une agence (enlever tous les employés et véhicules)")
    @ApiResponse(
            responseCode = "200",
            description = "Agence désaffectée"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Agence introuvable"
    )
    public ResponseEntity<AgenceDTO> desaffecter(@PathVariable Long id) {
        AgenceDTO desaffectee = agenceService.desaffecter(id);
        return ResponseEntity.ok(desaffectee);
    }

    /**
     * Atelier 8 - Exercice 5 : agence par ville
     */
    @GetMapping("/ville")
    @Operation(summary = "Trouver une agence par ville")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Aucune agence dans cette ville")
    public ResponseEntity<AgenceDTO> findByVille(@RequestParam String ville) {
        return agenceService.findByVille(ville)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Atelier 8 - Exercice 5 : agence dont le nom contient une chaîne
     */
    @GetMapping("/nom")
    @Operation(summary = "Trouver une agence dont le nom contient une chaîne")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Aucune agence trouvée")
    public ResponseEntity<AgenceDTO> findByNomContaining(@RequestParam String nom) {
        return agenceService.findByNomContaining(nom)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

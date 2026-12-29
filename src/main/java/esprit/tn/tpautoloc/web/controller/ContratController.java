package esprit.tn.tpautoloc.web.controller;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import esprit.tn.tpautoloc.web.dto.ContratDTO;
import esprit.tn.tpautoloc.service.IContratService;

/**
 * ContratController - REST Controller pour gérer les contrats
 * ATELIER 7: Retourne ContratDTO au lieu de Contrat (entité JPA)
 */
@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(
        name = "Contrats",
        description = "Gestion des contrats de location"
)
public class ContratController {

    private final IContratService contratService;

    @GetMapping
    @Operation(summary = "Lister tous les contrats")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des contrats récupérée"
    )
    public ResponseEntity<List<ContratDTO>> findAll() {
        return ResponseEntity.ok(contratService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un contrat par ID")
    @ApiResponse(
            responseCode = "200",
            description = "Contrat trouvé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Contrat introuvable"
    )
    public ResponseEntity<ContratDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(contratService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un contrat")
    @ApiResponse(
            responseCode = "201",
            description = "Contrat créé"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    public ResponseEntity<ContratDTO> create(@Valid @RequestBody ContratDTO contratDTO) {
        ContratDTO created = contratService.create(contratDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un contrat")
    @ApiResponse(
            responseCode = "200",
            description = "Contrat modifié"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Contrat introuvable"
    )
    public ResponseEntity<ContratDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody ContratDTO contratDTO) {
        return ResponseEntity.ok(contratService.update(id, contratDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un contrat")
    @ApiResponse(
            responseCode = "204",
            description = "Contrat supprimé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Contrat introuvable"
    )
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        contratService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Atelier 8 - Partie II - Exercice 9.2 : contrats arrivant à échéance (JPQL)
     */
    @GetMapping("/echeance-proche")
    @Operation(summary = "Contrats dont la date de fin est entre aujourdhui et dateLimite")
    @ApiResponse(responseCode = "200", description = "Liste des contrats")
    public ResponseEntity<List<ContratDTO>> trouverContratsAEcheanceProche(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate aujourdhui,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateLimite) {
        return ResponseEntity.ok(contratService.trouverContratsAEcheanceProche(aujourdhui, dateLimite));
    }
}

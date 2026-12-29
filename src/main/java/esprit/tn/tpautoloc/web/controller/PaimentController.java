package esprit.tn.tpautoloc.web.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import  esprit.tn.tpautoloc.domain.Paiement;
import  esprit.tn.tpautoloc.service.IPaiementService;
import esprit.tn.tpautoloc.web.dto.PaiementDTO;

@RestController
@RequestMapping("/paiements")
@RequiredArgsConstructor
@Tag(
        name = "Paiements",
        description = "Consultation et gestion des paiements des contrats"
)
public class PaimentController {

    private final IPaiementService paiementService;

    @GetMapping
    @Operation(summary = "Lister tous les paiements")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des paiements récupérée"
    )
    public List<Paiement> findAll() {
        return paiementService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un paiement par ID")
    @ApiResponse(
            responseCode = "200",
            description = "Paiement trouvé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Paiement introuvable"
    )
    public Paiement findById(
            @Parameter(description = "Identifiant du paiement")
            @PathVariable Long id) {

        return paiementService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Créer un paiement")
    @ApiResponse(
            responseCode = "201",
            description = "Paiement créé"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou contrat introuvable"
    )
    public ResponseEntity<PaiementDTO> create(
            @Valid @RequestBody PaiementDTO paiementDTO) {
        PaiementDTO created = paiementService.create(paiementDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un paiement")
    @ApiResponse(
            responseCode = "200",
            description = "Paiement modifié"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Paiement introuvable"
    )
    public ResponseEntity<PaiementDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody PaiementDTO paiementDTO) {
        PaiementDTO updated = paiementService.update(id, paiementDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un paiement")
    @ApiResponse(
            responseCode = "204",
            description = "Paiement supprimé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Paiement introuvable"
    )
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        paiementService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
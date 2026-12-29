package esprit.tn.tpautoloc.web.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import esprit.tn.tpautoloc.web.dto.ClientDTO;
import esprit.tn.tpautoloc.service.IClientService;

/**
 * ClientController - REST Controller pour gérer les clients
 * ATELIER 7: Retourne ClientDTO au lieu de Client (entité JPA)
 */
@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
@Tag(
        name = "Clients",
        description = "Gestion des clients AutoLoc"
)
public class ClientController {

    private final IClientService clientService;

    @GetMapping
    @Operation(summary = "Lister tous les clients")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des clients récupérée"
    )
    public ResponseEntity<List<ClientDTO>> findAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un client par ID")
    @ApiResponse(
            responseCode = "200",
            description = "Client trouvé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Client introuvable"
    )
    public ResponseEntity<ClientDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un client")
    @ApiResponse(
            responseCode = "201",
            description = "Client créé"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    public ResponseEntity<ClientDTO> create(@Valid @RequestBody ClientDTO clientDTO) {
        ClientDTO created = clientService.create(clientDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un client")
    @ApiResponse(
            responseCode = "200",
            description = "Client modifié"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Client introuvable"
    )
    public ResponseEntity<ClientDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody ClientDTO clientDTO) {
        return ResponseEntity.ok(clientService.update(id, clientDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un client")
    @ApiResponse(
            responseCode = "204",
            description = "Client supprimé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Client introuvable"
    )
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        clientService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ====== RECHERCHE 2.1 : Endpoints pour les requêtes avancées ======

    /**
     * 2.1 Trouver un client par email
     */
    @GetMapping("/email/{email}")
    @Operation(summary = "Trouver un client par email")
    @ApiResponse(
            responseCode = "200",
            description = "Client trouvé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Client introuvable"
    )
    public ResponseEntity<ClientDTO> findByEmail(@PathVariable String email) {
        return clientService.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 2.1 Trouver un client par numéro de permis
     */
    @GetMapping("/numpermis/{numPermis}")
    @Operation(summary = "Trouver un client par numéro de permis")
    @ApiResponse(
            responseCode = "200",
            description = "Client trouvé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Client introuvable"
    )
    public ResponseEntity<ClientDTO> findByNumPermis(@PathVariable String numPermis) {
        return clientService.findByNumPermis(numPermis)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 2.1 Trouver clients dont le nom contient une chaîne
     */
    @GetMapping("/nom-containing/{nom}")
    @Operation(summary = "Trouver les clients dont le nom contient une chaîne")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des clients trouvés"
    )
    public ResponseEntity<List<ClientDTO>> findByNomContaining(@PathVariable String nom) {
        return ResponseEntity.ok(clientService.findByNomContaining(nom));
    }

    /**
     * 2.1 Vérifier l'existence d'un client par email
     */
    @GetMapping("/email-exists/{email}")
    @Operation(summary = "Vérifier l'existence d'un client par email")
    @ApiResponse(
            responseCode = "200",
            description = "Résultat de la vérification"
    )
    public ResponseEntity<Boolean> existsByEmail(@PathVariable String email) {
        return ResponseEntity.ok(clientService.existsByEmail(email));
    }
}

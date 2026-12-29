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

import esprit.tn.tpautoloc.web.dto.EmployeDTO;
import esprit.tn.tpautoloc.service.IEmployeService;

/**
 * EmployeController - REST Controller pour gérer les employés
 * ATELIER 7: Retourne EmployeDTO au lieu de Employe (entité JPA)
 */
@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
@Tag(
        name = "Employes",
        description = "Gestion des employés d'AutoLoc"
)
public class EmployeController {

    private final IEmployeService employeService;

    @GetMapping
    @Operation(summary = "Lister tous les employés")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des employés récupérée"
    )
    public ResponseEntity<List<EmployeDTO>> findAll() {
        return ResponseEntity.ok(employeService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un employé par ID")
    @ApiResponse(
            responseCode = "200",
            description = "Employé trouvé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Employé introuvable"
    )
    public ResponseEntity<EmployeDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(employeService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Ajouter un employé")
    @ApiResponse(
            responseCode = "201",
            description = "Employé créé"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    public ResponseEntity<EmployeDTO> create(@Valid @RequestBody EmployeDTO employeDTO) {
        EmployeDTO created = employeService.create(employeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un employé")
    @ApiResponse(
            responseCode = "200",
            description = "Employé modifié"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Employé introuvable"
    )
    public ResponseEntity<EmployeDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeDTO employeDTO) {
        return ResponseEntity.ok(employeService.update(id, employeDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un employé")
    @ApiResponse(
            responseCode = "204",
            description = "Employé supprimé"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Employé introuvable"
    )
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        employeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 1.4 Affecter un employé à une agence
     */
    @PutMapping("/{employeId}/affecter-agence/{agenceId}")
    @Operation(summary = "Affecter un employé à une agence")
    @ApiResponse(
            responseCode = "200",
            description = "Employé affecté à l'agence"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Employé ou Agence introuvable"
    )
    @ApiResponse(
            responseCode = "400",
            description = "L'employé est déjà affecté à cette agence"
    )
    public ResponseEntity<EmployeDTO> affecterEmployeAAgence(
            @PathVariable Long employeId,
            @PathVariable Long agenceId) {
        return ResponseEntity.ok(employeService.affecterEmployeAAgence(employeId, agenceId));
    }

    /**
     * 1.4 Désaffecter un employé d'une agence
     */
    @PutMapping("/{employeId}/desaffecter-agence")
    @Operation(summary = "Désaffecter un employé d'une agence")
    @ApiResponse(
            responseCode = "200",
            description = "Employé désaffecté"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Employé introuvable"
    )
    @ApiResponse(
            responseCode = "400",
            description = "L'employé n'est pas affecté à une agence"
    )
    public ResponseEntity<EmployeDTO> desaffecterEmployeDeAgence(
            @PathVariable Long employeId) {
        return ResponseEntity.ok(employeService.desaffecterEmployeDeAgence(employeId));
    }

    /**
     * Atelier 8 - Exercice 4 : employés d'une agence (par nom d'agence)
     */
    @GetMapping("/agence-nom")
    @Operation(summary = "Trouver les employés d'une agence par son nom")
    @ApiResponse(responseCode = "200", description = "Liste des employés trouvés")
    public ResponseEntity<List<EmployeDTO>> findByAgenceNom(@RequestParam String nomAgence) {
        return ResponseEntity.ok(employeService.findByAgenceNom(nomAgence));
    }

    /**
     * Atelier 8 - Exercice 4 : employés d'une agence avec un rôle donné
     */
    @GetMapping("/agence-role")
    @Operation(summary = "Trouver les employés d'une agence ayant un rôle donné")
    @ApiResponse(responseCode = "200", description = "Liste des employés trouvés")
    public ResponseEntity<List<EmployeDTO>> findByAgenceIdAndRole(
            @RequestParam Long agenceId,
            @RequestParam esprit.tn.tpautoloc.domain.enums.RoleEmploye role) {
        return ResponseEntity.ok(employeService.findByAgenceIdAndRole(agenceId, role));
    }

    /**
     * Atelier 8 - Exercice 4 : employés dont le nom contient une chaîne
     */
    @GetMapping("/nom")
    @Operation(summary = "Trouver les employés dont le nom contient une chaîne")
    @ApiResponse(responseCode = "200", description = "Liste des employés trouvés")
    public ResponseEntity<List<EmployeDTO>> findByNomContaining(@RequestParam String nom) {
        return ResponseEntity.ok(employeService.findByNomContaining(nom));
    }
}

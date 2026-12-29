package esprit.tn.tpautoloc.web.controller;

import org.springframework.data.domain.PageRequest;
import esprit.tn.tpautoloc.service.IContratService;
import esprit.tn.tpautoloc.web.dto.TopClientDTO;
import esprit.tn.tpautoloc.web.dto.ChiffreAffaireAgenceDTO;

import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import esprit.tn.tpautoloc.domain.enums.StatutReservation;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import esprit.tn.tpautoloc.service.IReservationService;
import esprit.tn.tpautoloc.web.dto.ReservationRequestDTO;
import esprit.tn.tpautoloc.web.dto.ReservationResponseDTO;
import esprit.tn.tpautoloc.web.validator.ReservationRequestValidator;
import org.springframework.validation.BindingResult;

/**
 * ReservationController - REST Controller pour gérer les réservations
 * 
 * 3.3 Adapter les contrôleurs REST
 * - Accepte ReservationRequestDTO en POST
 * - Retourne ReservationResponseDTO en réponse
 * - N'expose pas les entités JPA directement
 */
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(
        name = "Reservations",
        description = "Gestion des réservations de véhicules"
)
public class ReservationController {

    private final IReservationService reservationService;
    private final ReservationRequestValidator reservationRequestValidator;
    private final IContratService contratService;

    @GetMapping
    @Operation(summary = "Lister toutes les réservations")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des réservations récupérée"
    )
    public ResponseEntity<List<ReservationResponseDTO>> findAll() {
        List<ReservationResponseDTO> reservations = reservationService.findAll();
        return ResponseEntity.ok(reservations);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une réservation par ID")
    @ApiResponse(
            responseCode = "200",
            description = "Réservation trouvée"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Réservation introuvable"
    )
    public ResponseEntity<ReservationResponseDTO> findById(@PathVariable Long id) {
        ReservationResponseDTO reservation = reservationService.findById(id);
        return ResponseEntity.ok(reservation);
    }

    @PostMapping
    @Operation(summary = "Créer une réservation")
    @ApiResponse(
            responseCode = "201",
            description = "Réservation créée"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides ou ressource introuvable"
    )
    public ResponseEntity<?> create(
            @Valid @RequestBody ReservationRequestDTO dto,
            BindingResult result) {

        reservationRequestValidator.validate(dto, result);

        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(
                    result.getFieldErrors().stream()
                            .map(error -> error.getField() + " : " + error.getDefaultMessage())
                            .toList()
            );
        }

        ReservationResponseDTO created = reservationService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une réservation")
    @ApiResponse(
            responseCode = "200",
            description = "Réservation modifiée"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Réservation introuvable"
    )
    public ResponseEntity<ReservationResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody ReservationRequestDTO dto) {

        // Convertir DTO en entité pour la mise à jour
        esprit.tn.tpautoloc.domain.Reservation reservation = new esprit.tn.tpautoloc.domain.Reservation();
        reservation.setDateDebut(dto.getDateDebut());
        reservation.setDateFin(dto.getDateFin());
        reservation.setStatut(dto.getStatut());

        ReservationResponseDTO updated = reservationService.update(id, reservation);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une réservation")
    @ApiResponse(
            responseCode = "204",
            description = "Réservation supprimée"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Réservation introuvable"
    )
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{reservationId}/affecter-contrat/{contratId}")
    @Operation(summary = "Affecter un contrat à une réservation")
    @ApiResponse(
            responseCode = "200",
            description = "Contrat affecté à la réservation"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Réservation ou Contrat introuvable"
    )
    public ResponseEntity<ReservationResponseDTO> affecterContrat(
            @PathVariable Long reservationId,
            @PathVariable Long contratId) {
        ReservationResponseDTO result = reservationService.affecterContrat(reservationId, contratId);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{reservationId}/affecter-vehicule/{vehiculeId}")
    @Operation(summary = "Affecter un véhicule à une réservation")
    @ApiResponse(
            responseCode = "200",
            description = "Véhicule affecté à la réservation"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Réservation ou Véhicule introuvable"
    )
    public ResponseEntity<ReservationResponseDTO> affecterVehicule(
            @PathVariable Long reservationId,
            @PathVariable Long vehiculeId) {
        ReservationResponseDTO result = reservationService.affecterVehicule(reservationId, vehiculeId);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{reservationId}/affecter-client/{clientId}")
    @Operation(summary = "Affecter un client à une réservation")
    @ApiResponse(
            responseCode = "200",
            description = "Client affecté à la réservation"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Réservation ou Client introuvable"
    )
    public ResponseEntity<ReservationResponseDTO> affecterClient(
            @PathVariable Long reservationId,
            @PathVariable Long clientId) {
        ReservationResponseDTO result = reservationService.affecterClient(reservationId, clientId);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{reservationId}/desaffecter-contrat")
    @Operation(summary = "Désaffecter le contrat d'une réservation")
    @ApiResponse(
            responseCode = "200",
            description = "Contrat désaffecté"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Réservation introuvable"
    )
    public ResponseEntity<ReservationResponseDTO> desaffecterContrat(
            @PathVariable Long reservationId) {
        ReservationResponseDTO result = reservationService.desaffecterContrat(reservationId);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{reservationId}/desaffecter-vehicule")
    @Operation(summary = "Désaffecter le véhicule d'une réservation")
    @ApiResponse(
            responseCode = "200",
            description = "Véhicule désaffecté"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Réservation introuvable"
    )
    public ResponseEntity<ReservationResponseDTO> desaffecterVehicule(
            @PathVariable Long reservationId) {
        ReservationResponseDTO result = reservationService.desaffecterVehicule(reservationId);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{reservationId}/desaffecter-client")
    @Operation(summary = "Désaffecter le client d'une réservation")
    @ApiResponse(
            responseCode = "200",
            description = "Client désaffecté"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Réservation introuvable"
    )
    public ResponseEntity<ReservationResponseDTO> desaffecterClient(
            @PathVariable Long reservationId) {
        ReservationResponseDTO result = reservationService.desaffecterClient(reservationId);
        return ResponseEntity.ok(result);
    }

    /**
     * Atelier 8 - Exercice 3 : réservations d'un client
     */
    @GetMapping("/client")
    @Operation(summary = "Trouver les réservations d'un client")
    @ApiResponse(responseCode = "200", description = "Liste des réservations")
    public ResponseEntity<List<ReservationResponseDTO>> findByClientId(@RequestParam Long clientId) {
        return ResponseEntity.ok(reservationService.findByClientId(clientId));
    }

    /**
     * Atelier 8 - Exercice 3 : réservations par statut
     */
    @GetMapping("/statut")
    @Operation(summary = "Trouver les réservations par statut")
    @ApiResponse(responseCode = "200", description = "Liste des réservations")
    public ResponseEntity<List<ReservationResponseDTO>> findByStatut(@RequestParam StatutReservation statut) {
        return ResponseEntity.ok(reservationService.findByStatut(statut));
    }

    /**
     * Atelier 8 - Exercice 3 : réservations dont la date de début est dans un intervalle
     */
    @GetMapping("/date-debut-between")
    @Operation(summary = "Trouver les réservations dont la date de début est entre deux dates")
    @ApiResponse(responseCode = "200", description = "Liste des réservations")
    public ResponseEntity<List<ReservationResponseDTO>> findByDateDebutBetween(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(reservationService.findByDateDebutBetween(debut, fin));
    }

    /**
     * Atelier 8 - Exercice 3 : vérifier si un véhicule a une réservation avec un statut donné
     */
    @GetMapping("/exists")
    @Operation(summary = "Vérifier si un véhicule a une réservation avec un statut donné")
    @ApiResponse(responseCode = "200", description = "true / false")
    public ResponseEntity<Boolean> existsByVehiculeIdAndStatut(
            @RequestParam Long vehiculeId,
            @RequestParam StatutReservation statut) {
        return ResponseEntity.ok(reservationService.existsByVehiculeIdAndStatut(vehiculeId, statut));
    }

    /**
     * Atelier 8 - Partie II - Exercice 8.1 : top clients (JPQL + DTO)
     */
    @GetMapping("/top-clients")
    @Operation(summary = "Top des clients par nombre de réservations")
    @ApiResponse(responseCode = "200", description = "Liste des meilleurs clients")
    public ResponseEntity<List<TopClientDTO>> topClients(
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(reservationService.topClients(PageRequest.of(0, limit)));
    }

    /**
     * Atelier 8 - Partie II - Exercice 9.1 : chiffre d'affaires par agence (JPQL + DTO)
     */
    @GetMapping("/chiffre-affaires-agences")
    @Operation(summary = "Chiffre d'affaires par agence")
    @ApiResponse(responseCode = "200", description = "Liste des agences et de leur chiffre d'affaires")
    public ResponseEntity<List<ChiffreAffaireAgenceDTO>> chiffreAffaireParAgence() {
        return ResponseEntity.ok(contratService.chiffreAffaireParAgence());
    }
}

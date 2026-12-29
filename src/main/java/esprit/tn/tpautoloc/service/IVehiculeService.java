package esprit.tn.tpautoloc.service;

import java.time.LocalDate;

import java.util.List;
import java.math.BigDecimal;
import esprit.tn.tpautoloc.web.dto.VehiculeDTO;
import esprit.tn.tpautoloc.domain.enums.StatutVehicule;
import esprit.tn.tpautoloc.domain.enums.CategorieVehicule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IVehiculeService {
    VehiculeDTO create(VehiculeDTO vehiculeDTO);

    VehiculeDTO findById(Long id);

    List<VehiculeDTO> findAll();

    VehiculeDTO update(Long id, VehiculeDTO vehiculeDTO);

    void deleteById(Long id);

    /**
     * Affecter un véhicule à une agence
     * @param vehiculeId l'ID du véhicule
     * @param agenceId l'ID de l'agence
     * @return le véhicule modifié
     */
    VehiculeDTO affecterVehiculeAAgence(Long vehiculeId, Long agenceId);

    /**
     * Désaffecter un véhicule d'une agence
     * @param vehiculeId l'ID du véhicule
     * @return le véhicule modifié (agence = null)
     */
    VehiculeDTO desaffecterVehiculeDeAgence(Long vehiculeId);

    /**
     * Recherche 1.1: Trouver tous les véhicules d'une agence située dans une ville donnée
     */
    List<VehiculeDTO> findByAgenceVille(String ville);

    /**
     * Recherche 1.1: Trouver tous les véhicules d'un statut donné dans une agence donnée
     */
    List<VehiculeDTO> findByStatutAndAgenceId(StatutVehicule statut, Long agenceId);

    /**
     * Recherche 1.1: Trouver tous les véhicules d'un statut donné avec pagination
     */
    Page<VehiculeDTO> findByStatut(StatutVehicule statut, Pageable pageable);

    /**
     * Recherche 1.1: Trouver tous les véhicules d'une ville et d'une catégorie données
     */
    List<VehiculeDTO> findByAgenceVilleAndCategorie(String ville, CategorieVehicule categorie);

    /**
     * Recherche 1.1: Vérifier si un véhicule existe avec un ID et un statut donnés
     */
    boolean existsByIdAndStatut(Long vehiculeId, StatutVehicule statut);

    /**
     * Recherche 1.1: Compter les véhicules par statut
     */
    long countByStatut(StatutVehicule statut);

    /**
     * Recherche 1.1: Trouver tous les véhicules dont le tarif journalier est inférieur à une valeur donnée
     */
    List<VehiculeDTO> findByTarifJournalierLessThan(BigDecimal tarif);

    /**
     * Recherche 1.1: Trouver tous les véhicules dont le tarif journalier est supérieur à une valeur donnée
     */
    List<VehiculeDTO> findByTarifJournalierGreaterThan(BigDecimal tarif);

    /**
     * Recherche 1.1: Trier tous les véhicules par tarif journalier croissant
     */
    List<VehiculeDTO> findAllByOrderByTarifJournalierAsc();

    /**
     * Exercice 7.1 : véhicules disponibles par ville, catégorie et période
     */
    List<VehiculeDTO> rechercherVehiculesDisponibles(String ville, CategorieVehicule categorie,
                                                     LocalDate dateDebut, LocalDate dateFin);

    /**
     * Exercice 7.2 : véhicules dont la réservation est terminée (à libérer)
     */
    List<VehiculeDTO> trouverVehiculesAReleaser(LocalDate aujourdhui);
}

package esprit.tn.tpautoloc.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;

import esprit.tn.tpautoloc.domain.Vehicule;
import esprit.tn.tpautoloc.domain.enums.CategorieVehicule;
import esprit.tn.tpautoloc.domain.enums.StatutVehicule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    

    List<Vehicule> findByAgenceVille(String ville);
    

    List<Vehicule> findByStatutAndAgenceIdAgence(StatutVehicule statut, Long agenceId);
    

    Page<Vehicule> findByStatut(StatutVehicule statut, Pageable pageable);
    
    /**
     * Trouver tous les véhicules d'une ville et d'une catégorie données
     */
    List<Vehicule> findByAgenceVilleAndCategorie(String ville, CategorieVehicule categorie);
    

    boolean existsByIdVehiculeAndStatut(Long vehiculeId, StatutVehicule statut);
    

    long countByStatut(StatutVehicule statut);
    

    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
    
    /**
     * Trouver tous les véhicules dont le tarif journalier est supérieur à une valeur donnée
     */
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    
    /**
     * Trier tous les véhicules par tarif journalier croissant
     */
    List<Vehicule> findAllByOrderByTarifJournalierAsc();

    /**
     * Exercice 7.1 : véhicules disponibles par ville, catégorie et période.
     * - ville de l'agence + catégorie du véhicule
     * - le véhicule doit avoir le statut DISPONIBLE
     * - exclusion des véhicules ayant une réservation EN_ATTENTE ou CONFIRMEE
     *   qui chevauche la période [dateDebut, dateFin] (bornes incluses)
     */
    @Query("""
            SELECT v FROM Vehicule v
            WHERE v.agence.ville = :ville
              AND v.categorie = :categorie
              AND v.statut = esprit.tn.tpautoloc.domain.enums.StatutVehicule.DISPONIBLE
              AND NOT EXISTS (
                  SELECT r FROM Reservation r
                  WHERE r.vehicule = v
                    AND r.statut IN (esprit.tn.tpautoloc.domain.enums.StatutReservation.EN_ATTENTE,
                                     esprit.tn.tpautoloc.domain.enums.StatutReservation.CONFIRMEE)
                    AND r.dateDebut <= :dateFin
                    AND r.dateFin >= :dateDebut
              )
            """)
    List<Vehicule> rechercherVehiculesDisponibles(
            @Param("ville") String ville,
            @Param("categorie") CategorieVehicule categorie,
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin);

    /**
     * Exercice 7.2 : véhicules à libérer.
     * Véhicules LOUE dont une réservation CONFIRMEE est arrivée à son terme
     * (dateFin <= aujourdhui).
     */
    @Query("""
            SELECT DISTINCT v FROM Reservation r
            JOIN r.vehicule v
            WHERE r.statut = esprit.tn.tpautoloc.domain.enums.StatutReservation.CONFIRMEE
              AND r.dateFin <= :aujourdhui
              AND v.statut = esprit.tn.tpautoloc.domain.enums.StatutVehicule.LOUE
            """)
    List<Vehicule> trouverVehiculesAReleaser(
            @Param("aujourdhui") LocalDate aujourdhui);
}

package esprit.tn.tpautoloc.repository;

import esprit.tn.tpautoloc.domain.Contrat;
import esprit.tn.tpautoloc.web.dto.ChiffreAffaireAgenceDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    /**
     * Exercice 9.1 : chiffre d'affaires par agence.
     * Règles de calcul retenues :
     * - seuls les contrats valides (valide = true) sont pris en compte ;
     * - le contrat est rattaché à l'agence via sa réservation -> véhicule -> agence ;
     * - le chiffre d'affaires = somme des montantTotal des contrats.
     */
    @Query("""
            SELECT new esprit.tn.tpautoloc.web.dto.ChiffreAffaireAgenceDTO(
                a.idAgence, a.nom, SUM(c.montantTotal))
            FROM Contrat c
            JOIN c.reservation r
            JOIN r.vehicule v
            JOIN v.agence a
            WHERE c.valide = true
            GROUP BY a.idAgence, a.nom
            ORDER BY SUM(c.montantTotal) DESC
            """)
    List<ChiffreAffaireAgenceDTO> chiffreAffaireParAgence();

    /**
     * Exercice 9.2 : contrats arrivant à échéance dans l'intervalle donné.
     * Contrat n'a pas de "date d'échéance" : on utilise dateFin (fin du contrat).
     */
    @Query("""
            SELECT c FROM Contrat c
            WHERE c.dateFin BETWEEN :aujourdhui AND :dateLimite
            ORDER BY c.dateFin ASC
            """)
    List<Contrat> trouverContratsAEcheanceProche(
            @Param("aujourdhui") LocalDate aujourdhui,
            @Param("dateLimite") LocalDate dateLimite);
}

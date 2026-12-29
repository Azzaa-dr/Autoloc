package esprit.tn.tpautoloc.repository;

import esprit.tn.tpautoloc.domain.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface IPaiementRepository extends JpaRepository<Paiement, Long> {

    /**
     * Exercice 6 : Trouver les paiements d'un contrat
     * (findByContrat_Id adapté : l'identifiant de Contrat s'appelle idContrat)
     */
    List<Paiement> findByContrat_IdContrat(Long contratId);

    /**
     * Exercice 6 : Trouver les paiements effectués entre deux dates
     */
    List<Paiement> findByDatePaiementBetween(LocalDate debut, LocalDate fin);
}

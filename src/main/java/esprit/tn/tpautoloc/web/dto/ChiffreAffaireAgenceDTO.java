package esprit.tn.tpautoloc.web.dto;

import java.math.BigDecimal;

/**
 * Atelier 8 - Exercice 9.1 : chiffre d'affaires d'une agence
 */
public record ChiffreAffaireAgenceDTO(Long agenceId, String nomAgence, BigDecimal chiffreAffaires) {
}

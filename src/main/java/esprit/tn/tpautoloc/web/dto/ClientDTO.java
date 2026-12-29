package esprit.tn.tpautoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO pour Client
 * PARTIE 5: Validation des données
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {

    private Long idClient;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotBlank(message = "L'adresse email est obligatoire")
    @Email(message = "L'adresse email est invalide")
    private String email;

    private String numTelephone;
    private String numPermis;
    private String adresse;
    private LocalDate dateInscription;

    // Relations simplifiées
    private List<Long> reservationIds;
    private List<Long> contratIds;
}

package esprit.tn.tpautoloc.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "contrat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;

    private LocalDate dateSignature;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal montantTotal;
    private String description;
    private Boolean valide;

    // Plusieurs contrats appartiennent à un client
    @ManyToOne
    @JoinColumn(name = "id_client")
    private Client client;

    // Relation inverse avec Reservation
    @OneToOne(mappedBy = "contrat", cascade = CascadeType.ALL, orphanRemoval = true)
    private Reservation reservation;

    // Un contrat peut avoir plusieurs paiements
    @OneToMany(mappedBy = "contrat", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Paiement> paiements = new ArrayList<>();

    public void setVehicule(Vehicule vehicule) {
    }
}

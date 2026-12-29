package esprit.tn.tpautoloc.domain;

import esprit.tn.tpautoloc.domain.enums.CategorieVehicule;
import esprit.tn.tpautoloc.domain.enums.StatutVehicule;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "vehicule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;


    // Plusieurs véhicules appartiennent à une agence
    @ManyToOne
    @JoinColumn(name = "id_agence")
    private Agence agence;

    // Un véhicule peut avoir plusieurs réservations
    @OneToMany(mappedBy = "vehicule", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reservation> reservations=new ArrayList<>();

    // Un véhicule peut avoir plusieurs maintenances
    @OneToMany(mappedBy = "vehicule", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Maintenance> maintenances=new ArrayList<>();

    // Plusieurs véhicules peuvent avoir plusieurs équipements
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "id_vehicule"),
            inverseJoinColumns = @JoinColumn(name = "id_equipement")
    )
    private List<Equipement> equipements=new ArrayList<>();

    /**
     * Getter pour le prix par jour (conversion de BigDecimal en double)
     * Utilisé par les stratégies de tarification
     */
    public Double getPrixParJour() {
        return tarifJournalier != null ? tarifJournalier.doubleValue() : 100.0;
    }
}
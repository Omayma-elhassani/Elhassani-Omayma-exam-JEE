package ma.elhassani.omayma.assurance.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.elhassani.omayma.assurance.enums.StatutContrat;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

/**
 * Entité abstraite ContratAssurance - super-classe des 3 types de contrats.
 * Stratégie SINGLE_TABLE : une seule table avec une colonne discriminante TYPE_CONTRAT.
 */
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "TYPE_CONTRAT", discriminatorType = DiscriminatorType.STRING, length = 20)
@Data @NoArgsConstructor @AllArgsConstructor
public abstract class ContratAssurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date dateSouscription;

    @Enumerated(EnumType.STRING)
    private StatutContrat statut;

    @Temporal(TemporalType.DATE)
    private Date dateValidation;

    private double montantCotisation;
    private int dureeContrat;       // durée en mois
    private double tauxCouverture;  // taux en pourcentage (ex : 80.0)

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "contratAssurance", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Paiement> paiements;
}

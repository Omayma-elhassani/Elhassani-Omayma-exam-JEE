package ma.elhassani.omayma.assurance.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.elhassani.omayma.assurance.enums.TypePaiement;

import javax.persistence.*;
import java.util.Date;

/**
 * Entité Paiement - un paiement associé à un contrat d'assurance.
 */
@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Paiement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date date;

    private double montant;

    @Enumerated(EnumType.STRING)
    private TypePaiement type;

    @ManyToOne
    @JoinColumn(name = "contrat_id")
    private ContratAssurance contratAssurance;
}

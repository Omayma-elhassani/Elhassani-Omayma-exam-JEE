package ma.elhassani.omayma.assurance.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import ma.elhassani.omayma.assurance.enums.TypeLogement;

import javax.persistence.*;

/**
 * Contrat d'assurance habitation.
 */
@Entity
@DiscriminatorValue("HABITATION")
@Data @NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ContratAssuranceHabitation extends ContratAssurance {

    @Enumerated(EnumType.STRING)
    private TypeLogement typeLogement;

    private String adresseLogement;
    private double superficie;
}

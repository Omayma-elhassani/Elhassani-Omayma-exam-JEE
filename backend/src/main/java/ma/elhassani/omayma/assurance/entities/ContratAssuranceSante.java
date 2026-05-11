package ma.elhassani.omayma.assurance.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import ma.elhassani.omayma.assurance.enums.NiveauCouverture;

import javax.persistence.*;

/**
 * Contrat d'assurance santé.
 */
@Entity
@DiscriminatorValue("SANTE")
@Data @NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ContratAssuranceSante extends ContratAssurance {

    @Enumerated(EnumType.STRING)
    private NiveauCouverture niveauCouverture;

    private int nombrePersonnesCouvertes;
}

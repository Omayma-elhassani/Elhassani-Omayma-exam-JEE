package ma.elhassani.omayma.assurance.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

/**
 * Contrat d'assurance automobile.
 */
@Entity
@DiscriminatorValue("AUTO")
@Data @NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ContratAssuranceAutomobile extends ContratAssurance {
    private String numeroImmatriculation;
    private String marqueVehicule;
    private String modeleVehicule;
}

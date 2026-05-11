package ma.elhassani.omayma.assurance.dtos;

import lombok.Data;
import lombok.EqualsAndHashCode;
import ma.elhassani.omayma.assurance.enums.NiveauCouverture;

@Data
@EqualsAndHashCode(callSuper = true)
public class ContratAssuranceSanteDTO extends ContratAssuranceDTO {
    private NiveauCouverture niveauCouverture;
    private int nombrePersonnesCouvertes;
}

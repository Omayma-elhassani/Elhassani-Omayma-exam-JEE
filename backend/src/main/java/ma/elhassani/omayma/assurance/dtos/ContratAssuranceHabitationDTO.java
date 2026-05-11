package ma.elhassani.omayma.assurance.dtos;

import lombok.Data;
import lombok.EqualsAndHashCode;
import ma.elhassani.omayma.assurance.enums.TypeLogement;

@Data
@EqualsAndHashCode(callSuper = true)
public class ContratAssuranceHabitationDTO extends ContratAssuranceDTO {
    private TypeLogement typeLogement;
    private String adresseLogement;
    private double superficie;
}

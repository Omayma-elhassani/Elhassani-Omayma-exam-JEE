package ma.elhassani.omayma.assurance.dtos;

import lombok.Data;
import ma.elhassani.omayma.assurance.enums.TypePaiement;

import java.util.Date;

@Data
public class PaiementDTO {
    private Long id;
    private Date date;
    private double montant;
    private TypePaiement type;
    private Long contratId;
}

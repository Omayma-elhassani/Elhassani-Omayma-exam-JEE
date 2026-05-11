package ma.elhassani.omayma.assurance.dtos;

import lombok.Data;
import ma.elhassani.omayma.assurance.enums.StatutContrat;

import java.util.Date;


@Data
public class ContratAssuranceDTO {
    private Long id;
    private Date dateSouscription;
    private StatutContrat statut;
    private Date dateValidation;
    private double montantCotisation;
    private int dureeContrat;
    private double tauxCouverture;
    private ClientDTO client;
}

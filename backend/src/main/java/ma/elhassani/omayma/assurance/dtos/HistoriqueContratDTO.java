package ma.elhassani.omayma.assurance.dtos;

import lombok.Data;

import java.util.List;


@Data
public class HistoriqueContratDTO {
    private Long contratId;
    private double montantCotisation;
    private int currentPage;
    private int totalPages;
    private int pageSize;
    private List<PaiementDTO> paiements;
}

package ma.elhassani.omayma.assurance.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.elhassani.omayma.assurance.dtos.PaiementDTO;
import ma.elhassani.omayma.assurance.exceptions.ContratAssuranceNotFoundException;
import ma.elhassani.omayma.assurance.exceptions.PaiementNotFoundException;
import ma.elhassani.omayma.assurance.services.AssuranceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/paiements")
@AllArgsConstructor
@CrossOrigin("*")
@Slf4j
@Tag(name = "Paiements", description = "API de gestion des paiements des contrats d'assurance")
public class PaiementRestController {

    private final AssuranceService assuranceService;

    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un paiement par son id")
    public PaiementDTO getPaiement(@PathVariable Long id) throws PaiementNotFoundException {
        return assuranceService.getPaiement(id);
    }

    @PostMapping("/{contratId}")
    @Operation(summary = "Ajouter un paiement à un contrat")
    public PaiementDTO ajouterPaiement(
            @PathVariable Long contratId,
            @RequestBody PaiementDTO paiementDTO) throws ContratAssuranceNotFoundException {
        return assuranceService.ajouterPaiement(paiementDTO, contratId);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un paiement")
    public void deletePaiement(@PathVariable Long id) {
        assuranceService.deletePaiement(id);
    }
}

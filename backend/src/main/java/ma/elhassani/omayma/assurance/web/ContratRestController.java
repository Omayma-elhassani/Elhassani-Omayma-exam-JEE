package ma.elhassani.omayma.assurance.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.elhassani.omayma.assurance.dtos.*;
import ma.elhassani.omayma.assurance.exceptions.ClientNotFoundException;
import ma.elhassani.omayma.assurance.exceptions.ContratAssuranceNotFoundException;
import ma.elhassani.omayma.assurance.services.AssuranceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@AllArgsConstructor
@CrossOrigin("*")
@Slf4j
@Tag(name = "Contrats d'assurance", description = "API de gestion des contrats d'assurance (Automobile, Habitation, Santé)")
public class ContratRestController {

    private final AssuranceService assuranceService;

    @GetMapping
    @Operation(summary = "Lister tous les contrats")
    public List<ContratAssuranceDTO> listContrats() {
        return assuranceService.listContrats();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un contrat par son id")
    public ContratAssuranceDTO getContrat(@PathVariable Long id) throws ContratAssuranceNotFoundException {
        return assuranceService.getContrat(id);
    }

    // ============ CREATION ============
    @PostMapping("/automobile/{clientId}")
    @Operation(summary = "Souscrire un contrat d'assurance automobile pour un client")
    public ContratAssuranceAutomobileDTO saveContratAutomobile(
            @PathVariable Long clientId,
            @RequestBody ContratAssuranceAutomobileDTO dto) throws ClientNotFoundException {
        return assuranceService.saveContratAutomobile(dto, clientId);
    }

    @PostMapping("/habitation/{clientId}")
    @Operation(summary = "Souscrire un contrat d'assurance habitation pour un client")
    public ContratAssuranceHabitationDTO saveContratHabitation(
            @PathVariable Long clientId,
            @RequestBody ContratAssuranceHabitationDTO dto) throws ClientNotFoundException {
        return assuranceService.saveContratHabitation(dto, clientId);
    }

    @PostMapping("/sante/{clientId}")
    @Operation(summary = "Souscrire un contrat d'assurance santé pour un client")
    public ContratAssuranceSanteDTO saveContratSante(
            @PathVariable Long clientId,
            @RequestBody ContratAssuranceSanteDTO dto) throws ClientNotFoundException {
        return assuranceService.saveContratSante(dto, clientId);
    }

    // ============ WORKFLOW ============
    @PutMapping("/{id}/valider")
    @Operation(summary = "Valider un contrat (passe le statut à VALIDE)")
    public ContratAssuranceDTO validerContrat(@PathVariable Long id) throws ContratAssuranceNotFoundException {
        return assuranceService.validerContrat(id);
    }

    @PutMapping("/{id}/resilier")
    @Operation(summary = "Résilier un contrat (passe le statut à RESILIE)")
    public ContratAssuranceDTO resilierContrat(@PathVariable Long id) throws ContratAssuranceNotFoundException {
        return assuranceService.resilierContrat(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un contrat")
    public void deleteContrat(@PathVariable Long id) {
        assuranceService.deleteContrat(id);
    }

    // ============ PAIEMENTS DU CONTRAT ============
    @GetMapping("/{id}/paiements")
    @Operation(summary = "Lister tous les paiements d'un contrat")
    public List<PaiementDTO> getPaiementsByContrat(@PathVariable Long id) {
        return assuranceService.listPaiementsByContrat(id);
    }
}

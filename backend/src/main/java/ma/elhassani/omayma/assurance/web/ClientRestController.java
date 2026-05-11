package ma.elhassani.omayma.assurance.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.elhassani.omayma.assurance.dtos.ClientDTO;
import ma.elhassani.omayma.assurance.dtos.ContratAssuranceDTO;
import ma.elhassani.omayma.assurance.exceptions.ClientNotFoundException;
import ma.elhassani.omayma.assurance.services.AssuranceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
@CrossOrigin("*")
@Slf4j
@Tag(name = "Clients", description = "API de gestion des clients")
public class ClientRestController {

    private final AssuranceService assuranceService;

    @GetMapping
    @Operation(summary = "Lister tous les clients")
    public List<ClientDTO> listClients() {
        return assuranceService.listClients();
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des clients par mot-clé")
    public List<ClientDTO> searchClients(@RequestParam(name = "keyword", defaultValue = "") String keyword) {
        return assuranceService.searchClients(keyword);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un client par son id")
    public ClientDTO getClient(@PathVariable Long id) throws ClientNotFoundException {
        return assuranceService.getClient(id);
    }

    @GetMapping("/{id}/contrats")
    @Operation(summary = "Lister tous les contrats d'un client")
    public List<ContratAssuranceDTO> getContratsByClient(@PathVariable Long id) {
        return assuranceService.getContratsByClient(id);
    }

    @PostMapping
    @Operation(summary = "Créer un nouveau client")
    public ClientDTO saveClient(@RequestBody ClientDTO clientDTO) {
        return assuranceService.saveClient(clientDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un client")
    public ClientDTO updateClient(@PathVariable Long id, @RequestBody ClientDTO clientDTO) throws ClientNotFoundException {
        return assuranceService.updateClient(id, clientDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un client")
    public void deleteClient(@PathVariable Long id) {
        assuranceService.deleteClient(id);
    }
}

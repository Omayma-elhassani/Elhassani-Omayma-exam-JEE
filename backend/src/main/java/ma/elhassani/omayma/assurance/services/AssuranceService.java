package ma.elhassani.omayma.assurance.services;

import ma.elhassani.omayma.assurance.dtos.*;
import ma.elhassani.omayma.assurance.exceptions.ClientNotFoundException;
import ma.elhassani.omayma.assurance.exceptions.ContratAssuranceNotFoundException;
import ma.elhassani.omayma.assurance.exceptions.PaiementNotFoundException;

import java.util.List;

/**
 * Interface de la couche service - définit toutes les opérations métier sur les contrats d'assurance.
 */
public interface AssuranceService {

    // ===== CLIENTS =====
    ClientDTO saveClient(ClientDTO clientDTO);
    List<ClientDTO> listClients();
    ClientDTO getClient(Long clientId) throws ClientNotFoundException;
    ClientDTO updateClient(Long clientId, ClientDTO clientDTO) throws ClientNotFoundException;
    void deleteClient(Long clientId);
    List<ClientDTO> searchClients(String keyword);

    // ===== CONTRATS =====
    ContratAssuranceAutomobileDTO saveContratAutomobile(ContratAssuranceAutomobileDTO dto, Long clientId) throws ClientNotFoundException;
    ContratAssuranceHabitationDTO saveContratHabitation(ContratAssuranceHabitationDTO dto, Long clientId) throws ClientNotFoundException;
    ContratAssuranceSanteDTO saveContratSante(ContratAssuranceSanteDTO dto, Long clientId) throws ClientNotFoundException;

    List<ContratAssuranceDTO> listContrats();
    ContratAssuranceDTO getContrat(Long contratId) throws ContratAssuranceNotFoundException;
    List<ContratAssuranceDTO> getContratsByClient(Long clientId);
    ContratAssuranceDTO validerContrat(Long contratId) throws ContratAssuranceNotFoundException;
    ContratAssuranceDTO resilierContrat(Long contratId) throws ContratAssuranceNotFoundException;
    void deleteContrat(Long contratId);

    // ===== PAIEMENTS =====
    PaiementDTO ajouterPaiement(PaiementDTO paiementDTO, Long contratId) throws ContratAssuranceNotFoundException;
    List<PaiementDTO> listPaiementsByContrat(Long contratId);
    PaiementDTO getPaiement(Long paiementId) throws PaiementNotFoundException;
    void deletePaiement(Long paiementId);
}

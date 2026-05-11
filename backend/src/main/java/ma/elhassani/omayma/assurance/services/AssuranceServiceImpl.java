package ma.elhassani.omayma.assurance.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.elhassani.omayma.assurance.dtos.*;
import ma.elhassani.omayma.assurance.entities.*;
import ma.elhassani.omayma.assurance.enums.StatutContrat;
import ma.elhassani.omayma.assurance.exceptions.ClientNotFoundException;
import ma.elhassani.omayma.assurance.exceptions.ContratAssuranceNotFoundException;
import ma.elhassani.omayma.assurance.exceptions.PaiementNotFoundException;
import ma.elhassani.omayma.assurance.mappers.AssuranceMapper;
import ma.elhassani.omayma.assurance.repositories.ClientRepository;
import ma.elhassani.omayma.assurance.repositories.ContratAssuranceRepository;
import ma.elhassani.omayma.assurance.repositories.PaiementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation de la couche service.
 */
@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class AssuranceServiceImpl implements AssuranceService {

    private final ClientRepository clientRepository;
    private final ContratAssuranceRepository contratRepository;
    private final PaiementRepository paiementRepository;
    private final AssuranceMapper mapper;

    // ============ CLIENTS ============
    @Override
    public ClientDTO saveClient(ClientDTO clientDTO) {
        log.info("Création d'un nouveau client : {}", clientDTO.getNom());
        Client client = mapper.fromClientDTO(clientDTO);
        Client saved = clientRepository.save(client);
        return mapper.fromClient(saved);
    }

    @Override
    public List<ClientDTO> listClients() {
        return clientRepository.findAll().stream()
                .map(mapper::fromClient)
                .collect(Collectors.toList());
    }

    @Override
    public ClientDTO getClient(Long clientId) throws ClientNotFoundException {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ClientNotFoundException("Client introuvable : " + clientId));
        return mapper.fromClient(client);
    }

    @Override
    public ClientDTO updateClient(Long clientId, ClientDTO clientDTO) throws ClientNotFoundException {
        Client existing = clientRepository.findById(clientId)
                .orElseThrow(() -> new ClientNotFoundException("Client introuvable : " + clientId));
        existing.setNom(clientDTO.getNom());
        existing.setEmail(clientDTO.getEmail());
        return mapper.fromClient(clientRepository.save(existing));
    }

    @Override
    public void deleteClient(Long clientId) {
        clientRepository.deleteById(clientId);
    }

    @Override
    public List<ClientDTO> searchClients(String keyword) {
        return clientRepository.searchClient("%" + keyword + "%").stream()
                .map(mapper::fromClient)
                .collect(Collectors.toList());
    }

    // ============ CONTRATS ============
    @Override
    public ContratAssuranceAutomobileDTO saveContratAutomobile(ContratAssuranceAutomobileDTO dto, Long clientId) throws ClientNotFoundException {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ClientNotFoundException("Client introuvable : " + clientId));
        ContratAssuranceAutomobile contrat = mapper.fromContratAutoDTO(dto);
        contrat.setClient(client);
        if (contrat.getDateSouscription() == null) contrat.setDateSouscription(new Date());
        if (contrat.getStatut() == null) contrat.setStatut(StatutContrat.EN_COURS);
        return mapper.fromContratAuto(contratRepository.save(contrat));
    }

    @Override
    public ContratAssuranceHabitationDTO saveContratHabitation(ContratAssuranceHabitationDTO dto, Long clientId) throws ClientNotFoundException {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ClientNotFoundException("Client introuvable : " + clientId));
        ContratAssuranceHabitation contrat = mapper.fromContratHabitationDTO(dto);
        contrat.setClient(client);
        if (contrat.getDateSouscription() == null) contrat.setDateSouscription(new Date());
        if (contrat.getStatut() == null) contrat.setStatut(StatutContrat.EN_COURS);
        return mapper.fromContratHabitation(contratRepository.save(contrat));
    }

    @Override
    public ContratAssuranceSanteDTO saveContratSante(ContratAssuranceSanteDTO dto, Long clientId) throws ClientNotFoundException {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ClientNotFoundException("Client introuvable : " + clientId));
        ContratAssuranceSante contrat = mapper.fromContratSanteDTO(dto);
        contrat.setClient(client);
        if (contrat.getDateSouscription() == null) contrat.setDateSouscription(new Date());
        if (contrat.getStatut() == null) contrat.setStatut(StatutContrat.EN_COURS);
        return mapper.fromContratSante(contratRepository.save(contrat));
    }

    @Override
    public List<ContratAssuranceDTO> listContrats() {
        return contratRepository.findAll().stream()
                .map(mapper::fromContrat)
                .collect(Collectors.toList());
    }

    @Override
    public ContratAssuranceDTO getContrat(Long contratId) throws ContratAssuranceNotFoundException {
        ContratAssurance contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ContratAssuranceNotFoundException("Contrat introuvable : " + contratId));
        return mapper.fromContrat(contrat);
    }

    @Override
    public List<ContratAssuranceDTO> getContratsByClient(Long clientId) {
        return contratRepository.findByClientId(clientId).stream()
                .map(mapper::fromContrat)
                .collect(Collectors.toList());
    }

    @Override
    public ContratAssuranceDTO validerContrat(Long contratId) throws ContratAssuranceNotFoundException {
        ContratAssurance contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ContratAssuranceNotFoundException("Contrat introuvable : " + contratId));
        contrat.setStatut(StatutContrat.VALIDE);
        contrat.setDateValidation(new Date());
        return mapper.fromContrat(contratRepository.save(contrat));
    }

    @Override
    public ContratAssuranceDTO resilierContrat(Long contratId) throws ContratAssuranceNotFoundException {
        ContratAssurance contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ContratAssuranceNotFoundException("Contrat introuvable : " + contratId));
        contrat.setStatut(StatutContrat.RESILIE);
        return mapper.fromContrat(contratRepository.save(contrat));
    }

    @Override
    public void deleteContrat(Long contratId) {
        contratRepository.deleteById(contratId);
    }

    // ============ PAIEMENTS ============
    @Override
    public PaiementDTO ajouterPaiement(PaiementDTO paiementDTO, Long contratId) throws ContratAssuranceNotFoundException {
        ContratAssurance contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ContratAssuranceNotFoundException("Contrat introuvable : " + contratId));
        Paiement paiement = mapper.fromPaiementDTO(paiementDTO);
        paiement.setContratAssurance(contrat);
        if (paiement.getDate() == null) paiement.setDate(new Date());
        return mapper.fromPaiement(paiementRepository.save(paiement));
    }

    @Override
    public List<PaiementDTO> listPaiementsByContrat(Long contratId) {
        return paiementRepository.findByContratAssuranceId(contratId).stream()
                .map(mapper::fromPaiement)
                .collect(Collectors.toList());
    }

    @Override
    public PaiementDTO getPaiement(Long paiementId) throws PaiementNotFoundException {
        Paiement paiement = paiementRepository.findById(paiementId)
                .orElseThrow(() -> new PaiementNotFoundException("Paiement introuvable : " + paiementId));
        return mapper.fromPaiement(paiement);
    }

    @Override
    public void deletePaiement(Long paiementId) {
        paiementRepository.deleteById(paiementId);
    }
}

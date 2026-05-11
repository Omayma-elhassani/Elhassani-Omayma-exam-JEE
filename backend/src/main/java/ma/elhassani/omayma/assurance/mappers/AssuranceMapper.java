package ma.elhassani.omayma.assurance.mappers;

import ma.elhassani.omayma.assurance.dtos.*;
import ma.elhassani.omayma.assurance.entities.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

/**
 * Mapper Entity ↔ DTO pour le domaine Assurance.
 */
@Service
public class AssuranceMapper {

    // ============ CLIENT ============
    public ClientDTO fromClient(Client client) {
        ClientDTO dto = new ClientDTO();
        BeanUtils.copyProperties(client, dto);
        return dto;
    }

    public Client fromClientDTO(ClientDTO dto) {
        Client client = new Client();
        BeanUtils.copyProperties(dto, client);
        return client;
    }

    // ============ CONTRAT AUTOMOBILE ============
    public ContratAssuranceAutomobileDTO fromContratAuto(ContratAssuranceAutomobile contrat) {
        ContratAssuranceAutomobileDTO dto = new ContratAssuranceAutomobileDTO();
        BeanUtils.copyProperties(contrat, dto);
        if (contrat.getClient() != null) dto.setClient(fromClient(contrat.getClient()));
        return dto;
    }

    public ContratAssuranceAutomobile fromContratAutoDTO(ContratAssuranceAutomobileDTO dto) {
        ContratAssuranceAutomobile contrat = new ContratAssuranceAutomobile();
        BeanUtils.copyProperties(dto, contrat);
        if (dto.getClient() != null) contrat.setClient(fromClientDTO(dto.getClient()));
        return contrat;
    }

    // ============ CONTRAT HABITATION ============
    public ContratAssuranceHabitationDTO fromContratHabitation(ContratAssuranceHabitation contrat) {
        ContratAssuranceHabitationDTO dto = new ContratAssuranceHabitationDTO();
        BeanUtils.copyProperties(contrat, dto);
        if (contrat.getClient() != null) dto.setClient(fromClient(contrat.getClient()));
        return dto;
    }

    public ContratAssuranceHabitation fromContratHabitationDTO(ContratAssuranceHabitationDTO dto) {
        ContratAssuranceHabitation contrat = new ContratAssuranceHabitation();
        BeanUtils.copyProperties(dto, contrat);
        if (dto.getClient() != null) contrat.setClient(fromClientDTO(dto.getClient()));
        return contrat;
    }

    // ============ CONTRAT SANTÉ ============
    public ContratAssuranceSanteDTO fromContratSante(ContratAssuranceSante contrat) {
        ContratAssuranceSanteDTO dto = new ContratAssuranceSanteDTO();
        BeanUtils.copyProperties(contrat, dto);
        if (contrat.getClient() != null) dto.setClient(fromClient(contrat.getClient()));
        return dto;
    }

    public ContratAssuranceSante fromContratSanteDTO(ContratAssuranceSanteDTO dto) {
        ContratAssuranceSante contrat = new ContratAssuranceSante();
        BeanUtils.copyProperties(dto, contrat);
        if (dto.getClient() != null) contrat.setClient(fromClientDTO(dto.getClient()));
        return contrat;
    }

    // ============ CONTRAT GENERIQUE (polymorphisme) ============
    public ContratAssuranceDTO fromContrat(ContratAssurance contrat) {
        if (contrat instanceof ContratAssuranceAutomobile) {
            return fromContratAuto((ContratAssuranceAutomobile) contrat);
        } else if (contrat instanceof ContratAssuranceHabitation) {
            return fromContratHabitation((ContratAssuranceHabitation) contrat);
        } else if (contrat instanceof ContratAssuranceSante) {
            return fromContratSante((ContratAssuranceSante) contrat);
        }
        return null;
    }

    // ============ PAIEMENT ============
    public PaiementDTO fromPaiement(Paiement paiement) {
        PaiementDTO dto = new PaiementDTO();
        BeanUtils.copyProperties(paiement, dto);
        if (paiement.getContratAssurance() != null) {
            dto.setContratId(paiement.getContratAssurance().getId());
        }
        return dto;
    }

    public Paiement fromPaiementDTO(PaiementDTO dto) {
        Paiement paiement = new Paiement();
        BeanUtils.copyProperties(dto, paiement);
        return paiement;
    }
}

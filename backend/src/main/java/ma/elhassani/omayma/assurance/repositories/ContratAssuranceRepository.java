package ma.elhassani.omayma.assurance.repositories;

import ma.elhassani.omayma.assurance.entities.ContratAssurance;
import ma.elhassani.omayma.assurance.enums.StatutContrat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContratAssuranceRepository extends JpaRepository<ContratAssurance, Long> {

    List<ContratAssurance> findByClientId(Long clientId);

    List<ContratAssurance> findByStatut(StatutContrat statut);
}

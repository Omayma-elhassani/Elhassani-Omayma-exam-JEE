package ma.elhassani.omayma.assurance.repositories;

import ma.elhassani.omayma.assurance.entities.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {

    List<Paiement> findByContratAssuranceId(Long contratId);
}

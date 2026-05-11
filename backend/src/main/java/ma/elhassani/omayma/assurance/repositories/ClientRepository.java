package ma.elhassani.omayma.assurance.repositories;

import ma.elhassani.omayma.assurance.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    @Query("SELECT c FROM Client c WHERE c.nom LIKE :keyword OR c.email LIKE :keyword")
    List<Client> searchClient(@Param("keyword") String keyword);
}

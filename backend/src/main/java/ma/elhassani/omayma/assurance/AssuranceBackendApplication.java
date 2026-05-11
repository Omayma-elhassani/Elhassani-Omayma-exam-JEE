package ma.elhassani.omayma.assurance;

import ma.elhassani.omayma.assurance.entities.*;
import ma.elhassani.omayma.assurance.enums.*;
import ma.elhassani.omayma.assurance.repositories.ClientRepository;
import ma.elhassani.omayma.assurance.repositories.ContratAssuranceRepository;
import ma.elhassani.omayma.assurance.repositories.PaiementRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

/**
 * Application principale - Gestion des Contrats d'Assurance
 * Examen JEE - ENSET 2026 - Elhassani Omayma
 */
@SpringBootApplication
public class AssuranceBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(AssuranceBackendApplication.class, args);
    }

    /**
     * CommandLineRunner pour tester la couche DAO en peuplant la base avec des données de test.
     */
    @Bean
    CommandLineRunner commandLineRunner(
            ClientRepository clientRepository,
            ContratAssuranceRepository contratRepository,
            PaiementRepository paiementRepository) {
        return args -> {
            // === 1. Création de quelques clients ===
            Stream.of("Omayma El Hassani", "Mohamed Alami", "Salma Bennani").forEach(nom -> {
                Client client = new Client();
                client.setNom(nom);
                client.setEmail(nom.toLowerCase().replace(" ", ".") + "@assurance.ma");
                clientRepository.save(client);
            });

            // === 2. Création de contrats pour chaque client ===
            clientRepository.findAll().forEach(client -> {
                // Contrat automobile
                ContratAssuranceAutomobile auto = new ContratAssuranceAutomobile();
                auto.setDateSouscription(new Date());
                auto.setStatut(StatutContrat.VALIDE);
                auto.setDateValidation(new Date());
                auto.setMontantCotisation(3500 + Math.random() * 2000);
                auto.setDureeContrat(12);
                auto.setTauxCouverture(80.0);
                auto.setNumeroImmatriculation("123456-A-78");
                auto.setMarqueVehicule("Renault");
                auto.setModeleVehicule("Clio");
                auto.setClient(client);
                contratRepository.save(auto);

                // Contrat habitation
                ContratAssuranceHabitation hab = new ContratAssuranceHabitation();
                hab.setDateSouscription(new Date());
                hab.setStatut(StatutContrat.EN_COURS);
                hab.setMontantCotisation(2000 + Math.random() * 1500);
                hab.setDureeContrat(24);
                hab.setTauxCouverture(75.0);
                hab.setTypeLogement(TypeLogement.APPARTEMENT);
                hab.setAdresseLogement("123 Rue Mohammed V, Casablanca");
                hab.setSuperficie(95.5);
                hab.setClient(client);
                contratRepository.save(hab);

                // Contrat santé
                ContratAssuranceSante sante = new ContratAssuranceSante();
                sante.setDateSouscription(new Date());
                sante.setStatut(StatutContrat.VALIDE);
                sante.setDateValidation(new Date());
                sante.setMontantCotisation(5000 + Math.random() * 3000);
                sante.setDureeContrat(12);
                sante.setTauxCouverture(90.0);
                sante.setNiveauCouverture(NiveauCouverture.PREMIUM);
                sante.setNombrePersonnesCouvertes(4);
                sante.setClient(client);
                contratRepository.save(sante);
            });

            // === 3. Création de paiements pour chaque contrat ===
            contratRepository.findAll().forEach(contrat -> {
                for (int i = 0; i < 5; i++) {
                    Paiement paiement = new Paiement();
                    Calendar cal = Calendar.getInstance();
                    cal.add(Calendar.MONTH, -i);
                    paiement.setDate(cal.getTime());
                    paiement.setMontant(Math.random() * 1000 + 500);
                    paiement.setType(i == 0 ? TypePaiement.PAIEMENT_ANNUEL
                            : (i == 4 ? TypePaiement.PAIEMENT_EXCEPTIONNEL : TypePaiement.MENSUALITE));
                    paiement.setContratAssurance(contrat);
                    paiementRepository.save(paiement);
                }
            });

            System.out.println("=====================================================");
            System.out.println(" Données de test injectées avec succès :");
            System.out.println("   - Clients   : " + clientRepository.count());
            System.out.println("   - Contrats  : " + contratRepository.count());
            System.out.println("   - Paiements : " + paiementRepository.count());
            System.out.println("=====================================================");
        };
    }
}

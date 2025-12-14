package tn.esprit.gamix.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.gamix.Entities.Programme;
import tn.esprit.gamix.Entities.Utilisateur;

@Repository
public interface ProgrammeRepo extends JpaRepository<Programme, Long> {
    Programme findByPrNom(String prNom);

}

package tn.esprit.gamix.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.gamix.Entities.Chaine;
import tn.esprit.gamix.Entities.Utilisateur;

import java.util.List;

@Repository
public interface ChaineRepo extends JpaRepository<Chaine, Long> {

    @Query("SELECT c, COUNT(p) as favoriteCount " +
            "FROM Programme p " +           // Commencer par Programme
            "JOIN p.chaine c " +            // Joindre avec Chaine via l'attribut 'chaine' de Programme
            "JOIN p.utilisateurs u " +      // Joindre avec les utilisateurs
            "GROUP BY c " +                 // Grouper par Chaine
            "ORDER BY favoriteCount DESC")  // Trier par nombre de favoris décroissant
    List<Object[]> findChainesOrderedByFavoriteCount();
}

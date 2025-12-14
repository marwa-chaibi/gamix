package tn.esprit.gamix.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.gamix.Entities.Profession;
import tn.esprit.gamix.Entities.Thematique;
import tn.esprit.gamix.Entities.Utilisateur;

import java.sql.Date;
import java.util.List;

@Repository
public interface UtilisateurRepo extends JpaRepository<Utilisateur, Long> {
    @Query("SELECT u FROM Utilisateur u WHERE u.usrNom = :nom")
    Utilisateur findUtilisateurByNom(@Param("nom") String nom);
    @Query("""
        SELECT DISTINCT u
        FROM Utilisateur u
        JOIN u.programmes p
        JOIN p.chaine c
        WHERE u.profession = :prof
          AND u.usrDateInscription > :date
          AND c.chTheme = :theme
    """)
    List<Utilisateur> recupererUtilisateursJPQL(
            Profession prof,
            Date date,
            Thematique theme
    );

}

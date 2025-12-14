package tn.esprit.gamix.Aspect;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class GamixAspect {

    // Après l’exécution de toute méthode "ajouter*" dans le package service
    @AfterReturning(
            "execution(* tn.esprit.gamix.Services.*.ajouter*(..))"
    )
    public void afficherMessageSucces() {
        System.out.println("Exécution Réussie !");
    }
}

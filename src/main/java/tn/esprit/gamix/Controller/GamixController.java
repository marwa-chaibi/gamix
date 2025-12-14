package tn.esprit.gamix.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gamix.Entities.Profession;
import tn.esprit.gamix.Entities.Programme;
import tn.esprit.gamix.Entities.Thematique;
import tn.esprit.gamix.Entities.Utilisateur;
import tn.esprit.gamix.Services.IGamixService;

import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/gamix")
@RequiredArgsConstructor

public class GamixController {
    @Autowired
    private IGamixService gamixService;

    @PostMapping("/user")
    public Utilisateur ajouterUtilisateur(@RequestBody Utilisateur u) {
        return gamixService.ajouterUtilisateur(u);
    }
    @PostMapping("/programme")
        public Programme ajouterProgrammeEtChaine(@RequestBody Programme p){
            return gamixService.ajouterProgrammeEtChaine(p);

    }
    @PostMapping("/programme/{chId}")
    public Programme ajouterProgrammeEtAffecterChaine (@RequestBody Programme p, @PathVariable Long chId){
        return gamixService.ajouterProgrammeEtAffecterChaine(p,chId);
    }
    @PutMapping("/affecter/{prNom}/{usrNom}")
    public void affecterProgrammeAUtilisateur (@PathVariable String prNom,@PathVariable String usrNom){
         gamixService.affecterProgrammeAUtilisateur(prNom ,usrNom);
    }

    @GetMapping("/utilisateurs/{profession}/{date}/{theme}")
    public List<Utilisateur> recupererUtilisateurs(Profession p, Date d, Thematique t){
        return gamixService.recupererUtilisateurs(p,d,t);
    }
    @GetMapping("/chaine")
    public void ordonnerChaines(){
        gamixService.ordonnerChaines();
    }
    @DeleteMapping("/desaffecter-programme")
    public ResponseEntity<String> desaffecterProgrammeDeUtilisateur(@RequestParam String prNom, @RequestParam String usrNom) {

        try {
            gamixService.desaffecterProgrammeDeUtilisateur(prNom, usrNom);
            return ResponseEntity.ok("Programme désaffecté avec succès de l'utilisateur");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }
}



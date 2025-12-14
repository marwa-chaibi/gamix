package tn.esprit.gamix.Services;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import tn.esprit.gamix.Entities.*;
import tn.esprit.gamix.Repositories.ChaineRepo;
import tn.esprit.gamix.Repositories.ProgrammeRepo;
import tn.esprit.gamix.Repositories.UtilisateurRepo;

import java.sql.Date;
import java.util.List;
import org.slf4j.Logger;
@Service
public class GamixServiceImp implements IGamixService {
    @Autowired private ChaineRepo chaineRepo;
    @Autowired private ProgrammeRepo programmeRepo;
    @Autowired private UtilisateurRepo utilisateurRepo;

    private static final Logger logger = LoggerFactory.getLogger(GamixServiceImp.class);


    @Override
    public Utilisateur ajouterUtilisateur (Utilisateur u){
        return utilisateurRepo.save(u);

    }
    @Override
    public Programme ajouterProgrammeEtChaine (Programme p){
        return programmeRepo.save(p);
    }
    @Override
    public Programme ajouterProgrammeEtAffecterChaine (Programme p, Long chId){
        Chaine chaine = chaineRepo.findById(chId).orElse(null);
        p.setChaine(chaine);
        return programmeRepo.save(p);

    }
    @Override
    public void affecterProgrammeAUtilisateur (String prNom, String usrNom){
        Utilisateur utilisateur = utilisateurRepo.findUtilisateurByNom(usrNom);
        Programme programme = programmeRepo.findByPrNom(prNom);
        // Affectation ManyToMany
        utilisateur.getProgrammes().add(programme);
        programme.getUtilisateurs().add(utilisateur);
        utilisateurRepo.save(utilisateur);
    }
    @Override
    public List<Utilisateur> recupererUtilisateurs(Profession p, Date d, Thematique t){
        return utilisateurRepo.recupererUtilisateursJPQL(p, d, t);
    }
    @Override
    public void ordonnerChaines(){
        List<Object[]> results = chaineRepo.findChainesOrderedByFavoriteCount();

        for (Object[] result : results) {
            Chaine chaine = (Chaine) result[0];
            Long count = (Long) result[1];

            logger.info("Chaine : {}. Nombre de fois où les programmes de cette Chaine sont marqués comme favoris : {}",
                    chaine.getChNom(), count);
        }
    }
    @Override
    public void desaffecterProgrammeDeUtilisateur (String prNom, String  usrNom) {
        Utilisateur utilisateur = utilisateurRepo.findUtilisateurByNom(usrNom);
        if (utilisateur == null) {
            throw new RuntimeException("Utilisateur non trouvé avec le nom: " + usrNom);
        }
        Programme programme = programmeRepo.findByPrNom(prNom);
        if (programme == null) {
            throw new RuntimeException("Programme non trouvé avec le nom: " + prNom);
        }
        if (utilisateur.getProgrammes().contains(programme)) {
            // Retirer le programme de la liste des favoris
            utilisateur.getProgrammes().remove(programme);
            programme.getUtilisateurs().remove(utilisateur);

            // Sauvegarder les modifications
            utilisateurRepo.save(utilisateur);
            programmeRepo.save(programme);

        }
    }
}





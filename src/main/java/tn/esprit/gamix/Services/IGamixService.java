package tn.esprit.gamix.Services;

import tn.esprit.gamix.Entities.Profession;
import tn.esprit.gamix.Entities.Programme;
import tn.esprit.gamix.Entities.Thematique;
import tn.esprit.gamix.Entities.Utilisateur;

import java.sql.Date;
import java.util.List;

public interface IGamixService {
    public Utilisateur ajouterUtilisateur (Utilisateur u);
    public Programme ajouterProgrammeEtChaine (Programme p);
    public Programme ajouterProgrammeEtAffecterChaine (Programme p, Long chId);
    public void affecterProgrammeAUtilisateur (String prNom, String usrNom);
    public List<Utilisateur> recupererUtilisateurs(Profession p, Date d, Thematique t);
    public void ordonnerChaines();
    public void desaffecterProgrammeDeUtilisateur (String prNom, String  usrNom);



}

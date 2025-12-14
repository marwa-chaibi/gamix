package tn.esprit.gamix.Entities;


import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Id;

import java.io.Serializable;
import java.sql.Date;
import java.util.Set;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode

public class Utilisateur implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long usrId;
    private String usrNom;
    private Date usrDateInscription ;
    @Enumerated(EnumType.STRING)
    private Profession profession;

    @ManyToMany(cascade = CascadeType.ALL)
    private Set<Programme> programmes ;






}

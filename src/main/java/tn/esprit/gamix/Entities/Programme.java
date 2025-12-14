package tn.esprit.gamix.Entities;


import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Id;

import java.io.Serializable;
import java.util.Set;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Programme implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prId ;
    private String prNom ;

    @ManyToMany(mappedBy="programmes", cascade = CascadeType.ALL)
    private Set<Utilisateur> utilisateurs ;

    @ManyToOne(cascade = CascadeType.ALL)
    private Chaine chaine ;


}

package ma.fstt.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "etudiant")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "suivies")

public class Etudiant implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id_etudiant ;

    private String nom;
    private String prenom;
    private String cne;
    private String adresse;
    private String niveau;

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL ,fetch = FetchType.LAZY)
    private List<Suivie> suivies = new ArrayList<>();

}

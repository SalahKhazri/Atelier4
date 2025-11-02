package ma.fstt.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="module")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "suivies")
public class Modula implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id_module ;

    @Column(name = "nom_module")
    private String nom;

    @Column(name = "coefficient")
    private Double coefficient;


    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Suivie> suivies = new ArrayList<>();

}

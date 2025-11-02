package ma.fstt.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "suivi")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Suivie implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id_suivie ;

    @Column(name = "note")
    private Double note;

    @Column(name = "date_suivie")
    private LocalDate date_suivie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_module")
    private Modula module;
}

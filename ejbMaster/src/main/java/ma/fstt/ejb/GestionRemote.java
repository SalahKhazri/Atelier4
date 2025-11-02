package ma.fstt.ejb;

import jakarta.ejb.Remote;
import ma.fstt.model.Etudiant;
import ma.fstt.model.Modula;
import ma.fstt.model.Suivie;

import java.util.List;

@Remote
public interface GestionRemote {
    void saveEtudiant(Etudiant etudiant);
    Etudiant findEtudiant(Long id);
    void updateEtudiant(Etudiant etudiant);
    void deleteEtudiant(Long id);
    List<Etudiant> findAllEtudiants();

    void saveModula(Modula modula);
    Modula findModula(Long id);
    List<Modula> findAllModulas();
    void updateModula(Modula modula);
    void deleteModula(Long id);

    void saveSuivie(Suivie suivie);
    Suivie findSuivie(Long id);
    List<Suivie> findAllSuivies();
    void updateSuivie(Suivie suivie);
    void deleteSuivie(Long id);
}

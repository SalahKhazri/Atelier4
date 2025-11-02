package ma.fstt.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import ma.fstt.model.Etudiant;
import ma.fstt.model.Modula;
import ma.fstt.model.Suivie;

import java.util.List;

@Stateless
public class GestionBean implements GestionRemote{

    @PersistenceContext(unitName = "cnx")
    private EntityManager em;


    @Override
    public void saveEtudiant(Etudiant etudiant) {
        em.persist(etudiant);
    }

    @Override
    public Etudiant findEtudiant(Long id) {
        return em.find(Etudiant.class, id);
    }

    @Override
    public void updateEtudiant(Etudiant etudiant) {
      em.merge(etudiant);
    }

    @Override
    public void deleteEtudiant(Long id) {
        Etudiant etudiant = findEtudiant(id);
        if(etudiant != null) em.remove(etudiant);
    }

    @Override
    public List<Etudiant> findAllEtudiants() {
        return em.createQuery("SELECT E FROM Etudiant E", Etudiant.class).getResultList();
    }

    @Override
    public void saveModula(Modula modula) {
        em.persist(modula);
    }

    @Override
    public Modula findModula(Long id) {
        return em.find(Modula.class, id);
    }

    @Override
    public List<Modula> findAllModulas() {
        return em.createQuery("SELECT E FROM Modula E", Modula.class).getResultList();

    }

    @Override
    public void updateModula(Modula modula) {
        em.merge(modula);
    }

    @Override
    public void deleteModula(Long id) {
        Modula modula = findModula(id);
       if(modula != null) em.remove(modula);
    }

    @Override
    public void saveSuivie(Suivie suivie) {
         em.persist(suivie);
    }

    @Override
    public Suivie findSuivie(Long id) {
        return em.find(Suivie.class, id);
    }

    @Override
    public List<Suivie> findAllSuivies() {
        return em.createQuery("SELECT E FROM Suivie E", Suivie.class).getResultList();

    }

    @Override
    public void updateSuivie(Suivie suivie) {
        em.merge(suivie);
    }

    @Override
    public void deleteSuivie(Long id) {
        Suivie suivie = findSuivie(id);
        if(suivie != null) em.remove(suivie);
    }
}

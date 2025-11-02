package ma.fstt.ejbclientatelier4.servlet;


import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.fstt.ejb.GestionRemote;
import ma.fstt.model.Etudiant;

import java.io.IOException;

@WebServlet(urlPatterns = "/etudiant/*")
public class EtudiantServlet extends HttpServlet {

    //call backent class Remote tha implements the class
    @EJB
    private GestionRemote gestion;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getPathInfo();

        switch (path != null ? path : "/") {
            case "/list" -> {
                req.setAttribute("etudiants", gestion.findAllEtudiants());
                req.getRequestDispatcher("/etudiants/list.jsp").forward(req, resp);
            }
            case "/add" -> req.getRequestDispatcher("/etudiants/add.jsp").forward(req, resp);
            case "/edit" -> {
                Long id = Long.valueOf(req.getParameter("id"));
                req.setAttribute("etudiant", gestion.findEtudiant(id));
                req.getRequestDispatcher("/etudiants/edit.jsp").forward(req, resp);
            }
            case "/delete" -> {
                Long id = Long.valueOf(req.getParameter("id"));
                gestion.deleteEtudiant(id);
                resp.sendRedirect("list?msg=Supprimé");
            }
            default -> resp.sendRedirect("list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String path = req.getPathInfo();

        Etudiant e = new Etudiant();
        if (path.equals("/edit")) {
            e = gestion.findEtudiant(Long.valueOf(req.getParameter("id")));
        }

        e.setNom(req.getParameter("nom"));
        e.setPrenom(req.getParameter("prenom"));
        e.setCne(req.getParameter("cne"));
        e.setAdresse(req.getParameter("adresse"));
        e.setNiveau(req.getParameter("niveau"));

        if (path.equals("/add")) {
            gestion.saveEtudiant(e);
            resp.sendRedirect("list?msg=Ajouté");
        } else {
            gestion.updateEtudiant(e);
            resp.sendRedirect("list?msg=Modifié");
        }
    }
}
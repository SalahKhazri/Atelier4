package ma.fstt.ejbclientatelier4.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.fstt.ejb.GestionRemote;
import ma.fstt.model.Suivie;

import java.io.IOException;

@WebServlet(urlPatterns = "/suivie/*")
public class SuivieServlet extends HttpServlet {
    @EJB
    private GestionRemote gestion;
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();

        switch (path != null ? path : "/") {
            case "/list" -> {
                req.setAttribute("suivis", gestion.findAllSuivies());
                req.getRequestDispatcher("/suivie/list.jsp").forward(req, resp);
            }
            case "/add" -> {
                req.setAttribute("etudiants", gestion.findAllEtudiants());
                req.setAttribute("modules", gestion.findAllModulas());
                req.getRequestDispatcher("/suivie/add.jsp").forward(req, resp);
            }
            case "/edit" -> {
                Long id = Long.valueOf(req.getParameter("id"));
                req.setAttribute("suivi", gestion.findSuivie(id));
                req.setAttribute("etudiants", gestion.findAllEtudiants());
                req.setAttribute("modules", gestion.findAllModulas());
                req.getRequestDispatcher("/suivie/edit.jsp").forward(req, resp);
            }
            case "/delete" -> {
                Long id = Long.valueOf(req.getParameter("id"));
                gestion.deleteSuivie(id);
                resp.sendRedirect("list?msg=Supprimé");
            }
            default -> resp.sendRedirect("list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        Suivie s = path.equals("/edit")
                ? gestion.findSuivie(Long.valueOf(req.getParameter("id")))
                : new Suivie();

        s.setEtudiant(gestion.findEtudiant(Long.valueOf(req.getParameter("etudiantId"))));
        s.setModule(gestion.findModula(Long.valueOf(req.getParameter("moduleId"))));
        s.setNote(Double.parseDouble(req.getParameter("note")));

        if (path.equals("/add")) {
            gestion.saveSuivie(s);
            resp.sendRedirect("list?msg=Note ajoutée");
        } else {
            gestion.updateSuivie(s);
            resp.sendRedirect("list?msg=Note modifiée");
        }
    }
}
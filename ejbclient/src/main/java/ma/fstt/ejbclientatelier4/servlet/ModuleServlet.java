package ma.fstt.ejbclientatelier4.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.fstt.ejb.GestionRemote;
import ma.fstt.model.Modula;

import java.io.IOException;


@WebServlet(urlPatterns = "/module/*")
public class ModuleServlet extends HttpServlet {
    //call backent class Remote tha implements the class
    @EJB
    private GestionRemote gestion;
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();

        switch (path != null ? path : "/") {
            case "/list" -> {
                req.setAttribute("modules",gestion.findAllModulas());
                req.getRequestDispatcher("/Modules/module.jsp").forward(req, resp);
            }
            case "/add" -> req.getRequestDispatcher("/module/add.jsp").forward(req, resp);
            case "/edit" -> {
                Long id = Long.valueOf(req.getParameter("id"));
                req.setAttribute("module", gestion.findModula(id));
                req.getRequestDispatcher("/module/edit.jsp").forward(req, resp);
            }
            case "/delete" -> {
                Long id = Long.valueOf(req.getParameter("id"));
                gestion.deleteModula(id);
                resp.sendRedirect("list?msg=Supprimé");
            }
            default -> resp.sendRedirect("list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String path = req.getPathInfo();
        Modula m = path.equals("/edit")
                ? gestion.findModula(Long.valueOf(req.getParameter("id")))  // ← NOM CORRECT
                : new Modula();

        m.setNom(req.getParameter("nom"));
        m.setCoefficient(Double.parseDouble(req.getParameter("coeff")));

        if (path.equals("/add")) {
            gestion.saveModula(m);
            resp.sendRedirect("list?msg=Ajouté");
        } else {
            gestion.updateModula(m);
            resp.sendRedirect("list?msg=Modifié");
        }
    }
}
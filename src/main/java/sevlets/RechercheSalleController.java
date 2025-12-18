package sevlets;

import model.RechercheSalle;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/user/recherche")
public class RechercheSalleController extends HttpServlet {

    @PersistenceContext
    private EntityManager em;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String typeSalle = req.getParameter("typeSalle");
        String capaciteStr = req.getParameter("capacite");
        int capacite = 0;
        if (capaciteStr != null && !capaciteStr.isEmpty()) {
            capacite = Integer.parseInt(capaciteStr);
        }

        try {
            // 1️⃣ Sauvegarder la recherche
            em.getTransaction().begin();
            RechercheSalle recherche = new RechercheSalle();
            recherche.setTypeSalle(typeSalle);
            recherche.setCapacite(capacite);
            em.persist(recherche);
            em.getTransaction().commit();

            // 2️⃣ Récupérer les stats globales
            List<Object[]> results = em.createQuery(
                "SELECT r.typeSalle, COUNT(r) FROM RechercheSalle r GROUP BY r.typeSalle ORDER BY COUNT(r) DESC",
                Object[].class)
                .getResultList();

            req.setAttribute("results", results);
            req.getRequestDispatcher("/WEB-INF/views/stat-recherche.jsp").forward(req, resp);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            req.setAttribute("error", "Erreur : " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/salle-recherche.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Simplement rediriger vers le formulaire de recherche
        req.getRequestDispatcher("/WEB-INF/views/salle-recherche.jsp").forward(req, resp);
    }
}

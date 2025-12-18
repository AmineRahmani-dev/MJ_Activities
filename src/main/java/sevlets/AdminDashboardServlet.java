package sevlets;

import model.Reservation;
import model.Salle;
import model.Utilisateur;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    @Inject
    private jakarta.persistence.EntityManager em; // Injection JPA

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            resp.sendRedirect(req.getContextPath() + "/WEB-INF/views//login.jsp");
            return;
        }

        try {
            // Récupérer les utilisateurs
            List<Utilisateur> utilisateurs = em.createQuery("SELECT u FROM Utilisateur u", Utilisateur.class)
                    .getResultList();
            int totalUsers = utilisateurs.size();

            // Récupérer les salles
            List<Salle> salles = em.createQuery("SELECT s FROM Salle s", Salle.class)
                    .getResultList();
            int totalSalles = salles.size();

            // Récupérer les réservations
            List<Reservation> reservations = em.createQuery("SELECT r FROM Reservation r", Reservation.class)
                    .getResultList();
            int totalReservations = reservations.size();

            // Mettre dans le request
            req.setAttribute("totalUsers", totalUsers);
            req.setAttribute("totalSalles", totalSalles);
            req.setAttribute("totalReservations", totalReservations);

            // Rediriger vers JSP dashboard
            req.getRequestDispatcher("/WEB-INF/views/dashboard-admin.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors du chargement du tableau de bord : " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/dashboard-admin.jsp").forward(req, resp);
        }
    }
}

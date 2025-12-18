package sevlets;

import model.Reservation;
import model.Salle;
import service.SalleService;
import model.RechercheSalle;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/user/salles")
public class SalleUserController extends HttpServlet {

    @Inject
    private SalleService salleService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String type = req.getParameter("type");
        String equipement = req.getParameter("equipement");
        String capaciteStr = req.getParameter("capacite");
        String dateStr = req.getParameter("date");

        Integer capacite = (capaciteStr != null && !capaciteStr.isEmpty()) ? Integer.parseInt(capaciteStr) : null;
        LocalDate date = (dateStr != null && !dateStr.isEmpty()) ? LocalDate.parse(dateStr) : null;

        List<Salle> salles = salleService.filterSalles(type, equipement, capacite, date);

        req.setAttribute("salles", salles);
        req.setAttribute("salleService", salleService); // pour récupérer réservations par salle dans JSP
        req.getRequestDispatcher("/WEB-INF/views/list-salles-user.jsp").forward(req, resp);
        
    }
}

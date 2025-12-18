package sevlets;

import model.Reservation;
import model.Salle;
import model.Utilisateur;
import util.MailUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/user/reservations")
public class ReservationUserController extends HttpServlet {

    @PersistenceContext
    private EntityManager em; // Injection JPA

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String salleIdStr = req.getParameter("salleId");
        if (salleIdStr == null) {
            resp.sendRedirect(req.getContextPath() + "/user/salles");
            return;
        }

        Long salleId = Long.parseLong(salleIdStr);
        Salle salle = em.find(Salle.class, salleId);
        req.setAttribute("salle", salle);

        req.getRequestDispatcher("/WEB-INF/views/reservation-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        Long userId = (Long) session.getAttribute("userId");
        String salleIdStr = req.getParameter("salleId");
        String debutStr = req.getParameter("dateDebut");
        String finStr = req.getParameter("dateFin");

        try {
            Long salleId = Long.parseLong(salleIdStr);
            Salle salle = em.find(Salle.class, salleId);
            Utilisateur utilisateur = em.find(Utilisateur.class, userId);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
            LocalDateTime dateDebut = LocalDateTime.parse(debutStr, formatter);
            LocalDateTime dateFin = LocalDateTime.parse(finStr, formatter);

            if (!dateDebut.isBefore(dateFin)) {
                throw new Exception("La date de début doit être avant la date de fin.");
            }

            // Vérifier si la salle est libre pour ce créneau
            List<Reservation> reservations = em.createQuery(
                    "SELECT r FROM Reservation r WHERE r.salle.id = :salleId AND " +
                            "(:debut < r.dateFin AND :fin > r.dateDebut)", Reservation.class)
                    .setParameter("salleId", salleId)
                    .setParameter("debut", dateDebut)
                    .setParameter("fin", dateFin)
                    .getResultList();

            if (!reservations.isEmpty()) {
                throw new Exception("La salle est déjà réservée pour ce créneau.");
            }

            // Créer la réservation
            Reservation reservation = new Reservation();
            reservation.setSalle(salle);
            reservation.setUtilisateur(utilisateur);
            reservation.setDateDebut(dateDebut);
            reservation.setDateFin(dateFin);

            em.getTransaction().begin();
            em.persist(reservation);
            em.getTransaction().commit();

            // 🔔 Envoi de notification par email
            try {
                String subject = "Confirmation de réservation - " + salle.getNom();
                String body = "Bonjour " + utilisateur.getNom() + ",\n\n" +
                        "Votre réservation de la salle " + salle.getNom() + " a été confirmée.\n" +
                        "Date de début : " + dateDebut + "\n" +
                        "Date de fin : " + dateFin + "\n\n" +
                        "Merci.";
                MailUtil.sendEmail(utilisateur.getEmail(), subject, body);
            } catch (Exception e) {
                System.err.println("Erreur lors de l'envoi de l'email: " + e.getMessage());
            }

            req.setAttribute("success", "Réservation effectuée avec succès !");
            req.getRequestDispatcher("/WEB-INF/views/reservation-success.jsp").forward(req, resp);

        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/reservation-form.jsp").forward(req, resp);
        }
    }
}

package sevlets;

import model.Utilisateur;
import model.Role;
import service.UtilisateurService;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {

    @Inject
    private UtilisateurService utilisateurService;
    

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String email = req.getParameter("email");
        String pwd = req.getParameter("password");

        try {
            Utilisateur u = utilisateurService.login(email, pwd);

            HttpSession session = req.getSession(true);
            session.setAttribute("userId", u.getId());
            session.setAttribute("role", u.getRole());
            session.setAttribute("nom", u.getNom());

            if (u.getRole() == Role.ADMIN) {
                resp.sendRedirect("/WEB-INF/views/dashboard-admin.jsp");
            } else {
                resp.sendRedirect("/WEB-INF/views/user.jsp");
            }

        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
    
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }
}

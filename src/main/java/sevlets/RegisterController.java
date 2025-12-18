package sevlets;

import service.UtilisateurService;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterController extends HttpServlet {

    @Inject
    private UtilisateurService utilisateurService;

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String nom = req.getParameter("nom");
        String email = req.getParameter("email");
        String pwd = req.getParameter("password");
        String retypePwd = req.getParameter("retypePassword");

        try {
            utilisateurService.register(nom, email, pwd, retypePwd);
            resp.sendRedirect("/WEB-INF/views/login.jsp");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }
}

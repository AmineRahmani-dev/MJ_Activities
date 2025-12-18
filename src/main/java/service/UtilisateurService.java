package service;

import model.Utilisateur;
import model.Role;
import util.SecurityUtil;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class UtilisateurService {

    @PersistenceContext
    private EntityManager em;

    public void register(String nom, String email, String pwd, String retypePwd) throws Exception {
        if (!pwd.equals(retypePwd)) {
            throw new Exception("Les mots de passe ne correspondent pas.");
        }

        Long count = em.createQuery(
            "SELECT COUNT(u) FROM Utilisateur u WHERE u.email = :email", Long.class)
            .setParameter("email", email)
            .getSingleResult();

        if (count > 0) {
            throw new Exception("Email déjà utilisé.");
        }

        Utilisateur u = new Utilisateur();
        u.setNom(nom);
        u.setEmail(email);
        u.setMotDePasse(SecurityUtil.hashPassword(pwd));
        u.setRole(Role.UTILISATEUR);

        em.persist(u);
    }

    public Utilisateur login(String email, String pwd) throws Exception {
        List<Utilisateur> users = em.createQuery(
            "SELECT u FROM Utilisateur u WHERE u.email = :email", Utilisateur.class)
            .setParameter("email", email)
            .getResultList();

        if (users.isEmpty()) {
            throw new Exception("Email incorrect.");
        }

        Utilisateur u = users.get(0);

        if (!SecurityUtil.checkPassword(pwd, u.getMotDePasse())) {
            throw new Exception("Mot de passe incorrect.");
        }

        return u;
    }

    public void resetPassword(String email) throws Exception {
        Utilisateur u = em.createQuery(
            "SELECT u FROM Utilisateur u WHERE u.email = :email", Utilisateur.class)
            .getSingleResult();

        String tempPwd = "MJ" + System.currentTimeMillis();
        u.setMotDePasse(SecurityUtil.hashPassword(tempPwd));
        em.merge(u);

        System.out.println("Mot de passe temporaire : " + tempPwd);
    }
}

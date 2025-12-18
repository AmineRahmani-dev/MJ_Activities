package service;

import model.Reservation;
import model.Salle;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Stateless
public class SalleService {

    @PersistenceContext
    private EntityManager em;

    // Liste de toutes les salles
    public List<Salle> getAllSalles() {
        return em.createQuery("SELECT s FROM Salle s", Salle.class).getResultList();
    }

    // Filtrage avancé
    public List<Salle> filterSalles(String type, String equipement, Integer capaciteMin, LocalDate date) {
        StringBuilder jpql = new StringBuilder("SELECT DISTINCT s FROM Salle s LEFT JOIN s.reservations r WHERE 1=1 ");
        Map<String, Object> params = new HashMap<>();

        if (type != null && !type.isEmpty()) {
            jpql.append("AND s.nom LIKE :type ");
            params.put("type", "%" + type + "%");
        }
        if (equipement != null && !equipement.isEmpty()) {
            jpql.append("AND s.localisation LIKE :equipement ");
            params.put("equipement", "%" + equipement + "%");
        }
        if (capaciteMin != null) {
            jpql.append("AND s.capacite >= :capaciteMin ");
            params.put("capaciteMin", capaciteMin);
        }
        if (date != null) {
            jpql.append("AND (r.dateDebut IS NULL OR r.dateFin < :date OR r.dateDebut > :date) ");
            params.put("date", date);
        }

        TypedQuery<Salle> query = em.createQuery(jpql.toString(), Salle.class);
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            query.setParameter(entry.getKey(), entry.getValue());
        }
        return query.getResultList();
    }

    // Récupérer toutes les réservations d'une salle
    public List<Reservation> getReservationsBySalle(Long salleId) {
        return em.createQuery("SELECT r FROM Reservation r WHERE r.salle.id = :id", Reservation.class)
                 .setParameter("id", salleId)
                 .getResultList();
    }
}

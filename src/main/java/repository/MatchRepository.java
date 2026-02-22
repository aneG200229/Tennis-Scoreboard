package repository;

import entities.MatchEntity;
import exception.DatabaseException;
import org.hibernate.Session;
import util.HibernateUtil;

import java.util.List;

public class MatchRepository {
    private static final MatchRepository INSTANCE = new MatchRepository();

    private MatchRepository() {

    }

    public void save(MatchEntity match) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.persist(match);
            session.getTransaction().commit();
        } catch (Exception e) {
            throw new DatabaseException("Database is unavailable", e);
        }
    }

    public long countAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT count(m) FROM MatchEntity m", Long.class).getSingleResult();
        } catch (Exception e) {
            throw new DatabaseException("Database is unavailable", e);
        }
    }

    public long countByPlayerName(String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String pattern = "%" + name.trim().toLowerCase() + "%";
            return session.createQuery("SELECT count(m) FROM MatchEntity m " +
                            "WHERE lower(m.player1.name) LIKE :name or lower(m.player2.name) LIKE :name", Long.class)
                    .setParameter("name", pattern)
                    .getSingleResult();
        } catch (Exception e) {
            throw new DatabaseException("Database is unavailable", e);
        }
    }

    public List<MatchEntity> findAll(int limit, int offset) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT m FROM MatchEntity m ORDER BY m.id DESC", MatchEntity.class).setFirstResult(offset)
                    .setMaxResults(limit).list();
        } catch (Exception e) {
            throw new DatabaseException("Database is unavailable", e);
        }
    }

    public List<MatchEntity> findByPlayerName(int limit, int offset, String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String pattern = "%" + name.trim().toLowerCase() + "%";
            return session.createQuery("SELECT m FROM MatchEntity m " +
                            "WHERE lower(m.player1.name) LIKE :name OR lower(m.player2.name) LIKE :name ORDER BY m.id DESC", MatchEntity.class)
                    .setFirstResult(offset).setMaxResults(limit).setParameter("name", pattern).list();
        } catch (Exception e) {
            throw new DatabaseException("Database is unavailable", e);
        }
    }


    public static MatchRepository getInstance() {
        return INSTANCE;
    }
}

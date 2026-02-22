package repository;

import entities.Player;
import exception.DatabaseException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.Optional;


public class PlayerRepository {
    private static final PlayerRepository INSTANCE = new PlayerRepository();

    private PlayerRepository() {
    }

    public Player save(Player player) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.persist(player);
            session.getTransaction().commit();
            return player;
        } catch (Exception e) {
            throw new DatabaseException("Database is unavailable", e);
        }
    }

    public Optional<Player> findByName(String playerName) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Player> query = session.createQuery("FROM Player WHERE name = :name"
                    , Player.class);
            query.setParameter("name", playerName);
            return query.uniqueResultOptional();
        } catch (Exception e) {
            throw new DatabaseException("Database is unavailable", e);
        }
    }

    public Player findOrCreate(String playerName) {
        Optional<Player> playerOptional = findByName(playerName);
        if (playerOptional.isEmpty()) {
            Player player = Player.builder().name(playerName).build();
            return save(player);
        }
        return playerOptional.get();
    }

    public static PlayerRepository getInstance() {
        return INSTANCE;
    }
}

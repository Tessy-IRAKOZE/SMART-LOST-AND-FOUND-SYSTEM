package daoimpl;

import dao.UserDao;
import java.util.List;
import model.User;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Tessy
 */

public class UserDaoImpl implements UserDao {

    @Override
    public void saveUser(User user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(user);
        tx.commit();
        session.close();
    }

    @Override
    public void updateUser(User user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(user);
        tx.commit();
        session.close();
    }

    @Override
    public void deleteUser(User user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(user);
        tx.commit();
        session.close();
    }

    @Override
    public User findUserById(Integer userId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        User user = (User) session.get(User.class, userId);
        session.close();
        return user;
    }

    @Override
    public User findUserByUsername(String username) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query query = session.createQuery("FROM User WHERE username = :username");
        query.setParameter("username", username);

        User user = (User) query.uniqueResult();

        session.close();
        return user;
    }

    @Override
    public List<User> findAllUsers() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query query = session.createQuery("FROM User");
        List<User> users = query.list();

        session.close();
        return users;
    }
}
package daoimpl;

import dao.NotificationDao;
import java.util.List;
import model.Notification;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Tessy
 */

public class NotificationDaoImpl implements NotificationDao {

    @Override
    public void saveNotification(Notification notification) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(notification);
        tx.commit();
        session.close();
    }

    @Override
    public void updateNotification(Notification notification) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(notification);
        tx.commit();
        session.close();
    }

    @Override
    public void deleteNotification(Notification notification) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(notification);
        tx.commit();
        session.close();
    }

    @Override
    public Notification findNotificationById(Integer notificationId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Notification notification = (Notification) session.get(Notification.class, notificationId);
        session.close();
        return notification;
    }

    @Override
    public Notification findByOtpCode(String otpCode) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Notification WHERE otpCode = :code");
        query.setParameter("code", otpCode);
        Notification notification = (Notification) query.uniqueResult();
        session.close();
        return notification;
    }

    @Override
    public List<Notification> findAllNotifications() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Notification");
        List<Notification> notifications = query.list();
        session.close();
        return notifications;
    }
}
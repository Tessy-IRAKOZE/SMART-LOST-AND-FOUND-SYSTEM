package daoimpl;

import dao.ItemDao;
import java.util.List;
import model.Item;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Tessy
 */

public class ItemDaoImpl implements ItemDao {

    @Override
    public void saveItem(Item item) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(item);
        tx.commit();
        session.close();
    }

    @Override
    public void updateItem(Item item) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(item);
        tx.commit();
        session.close();
    }

    @Override
    public void deleteItem(Item item) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(item);
        tx.commit();
        session.close();
    }

    @Override
    public Item findItemById(Integer itemId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Item item = (Item) session.get(Item.class, itemId);
        session.close();
        return item;
    }

    @Override
    public List<Item> findAllItems() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Item");
        List<Item> items = query.list();
        session.close();
        return items;
    }

    @Override
    public List<Item> findItemsByType(String itemType) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Item WHERE itemType = :type");
        query.setParameter("type", itemType);
        List<Item> items = query.list();
        session.close();
        return items;
    }

    @Override
    public List<Item> findItemsByStatus(String status) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Item WHERE status = :status");
        query.setParameter("status", status);
        List<Item> items = query.list();
        session.close();
        return items;
    }
}
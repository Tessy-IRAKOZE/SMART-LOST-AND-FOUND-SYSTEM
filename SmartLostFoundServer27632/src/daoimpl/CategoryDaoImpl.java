package daoimpl;

import dao.CategoryDao;
import java.util.List;
import model.Category;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Tessy
 */

public class CategoryDaoImpl implements CategoryDao {

    @Override
    public void saveCategory(Category category) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(category);
        tx.commit();
        session.close();
    }

    @Override
    public void updateCategory(Category category) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(category);
        tx.commit();
        session.close();
    }

    @Override
    public void deleteCategory(Category category) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(category);
        tx.commit();
        session.close();
    }

    @Override
    public Category findCategoryById(Integer categoryId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Category category = (Category) session.get(Category.class, categoryId);
        session.close();
        return category;
    }

    @Override
    public Category findCategoryByName(String categoryName) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Category WHERE categoryName = :name");
        query.setParameter("name", categoryName);
        Category category = (Category) query.uniqueResult();
        session.close();
        return category;
    }

    @Override
    public List<Category> findAllCategories() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Category");
        List<Category> categories = query.list();
        session.close();
        return categories;
    }
}
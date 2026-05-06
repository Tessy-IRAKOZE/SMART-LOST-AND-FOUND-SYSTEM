package daoimpl;

import dao.RoleDao;
import java.util.List;
import model.Role;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Tessy
 */

public class RoleDaoImpl implements RoleDao {

    @Override
    public void saveRole(Role role) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(role);
        tx.commit();
        session.close();
    }

    @Override
    public void updateRole(Role role) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(role);
        tx.commit();
        session.close();
    }

    @Override
    public void deleteRole(Role role) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(role);
        tx.commit();
        session.close();
    }

    @Override
    public Role findRoleById(Integer roleId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Role role = (Role) session.get(Role.class, roleId);
        session.close();
        return role;
    }

    @Override
    public Role findRoleByName(String roleName) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Role WHERE roleName = :roleName");
        query.setParameter("roleName", roleName);
        Role role = (Role) query.uniqueResult();
        session.close();
        return role;
    }

    @Override
    public List<Role> findAllRoles() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Role");
        List<Role> roles = query.list();
        session.close();
        return roles;
    }
}
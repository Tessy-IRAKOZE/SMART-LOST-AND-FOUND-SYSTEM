package daoimpl;

import dao.ClaimDao;
import java.util.List;
import model.Claim;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Tessy
 */

public class ClaimDaoImpl implements ClaimDao {

    @Override
    public void saveClaim(Claim claim) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(claim);
        tx.commit();
        session.close();
    }

    @Override
    public void updateClaim(Claim claim) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(claim);
        tx.commit();
        session.close();
    }

    @Override
    public void deleteClaim(Claim claim) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(claim);
        tx.commit();
        session.close();
    }

    @Override
    public Claim findClaimById(Integer claimId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Claim claim = (Claim) session.get(Claim.class, claimId);
        session.close();
        return claim;
    }

    @Override
    public List<Claim> findAllClaims() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Claim");
        List<Claim> claims = query.list();
        session.close();
        return claims;
    }

    @Override
    public List<Claim> findClaimsByStatus(String status) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Claim WHERE claimStatus = :status");
        query.setParameter("status", status);
        List<Claim> claims = query.list();
        session.close();
        return claims;
    }
}
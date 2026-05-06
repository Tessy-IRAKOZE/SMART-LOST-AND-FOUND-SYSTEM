package dao;

import java.util.List;
import model.Claim;

/**
 *
 * @author Tessy
 */

public interface ClaimDao {

    void saveClaim(Claim claim);

    void updateClaim(Claim claim);

    void deleteClaim(Claim claim);

    Claim findClaimById(Integer claimId);

    List<Claim> findAllClaims();

    List<Claim> findClaimsByStatus(String status); // PENDING, APPROVED, REJECTED
}
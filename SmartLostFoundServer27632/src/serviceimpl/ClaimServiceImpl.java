package serviceimpl;

import dao.ClaimDao;
import dao.ItemDao;
import daoimpl.ClaimDaoImpl;
import daoimpl.ItemDaoImpl;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.List;
import model.Claim;
import model.Item;
import service.ClaimService;

/**
 *
 * @author Tessy
 */

public class ClaimServiceImpl extends UnicastRemoteObject implements ClaimService {

    private ClaimDao claimDao = new ClaimDaoImpl();
    private ItemDao itemDao = new ItemDaoImpl();

    public ClaimServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public String submitClaim(Claim claim) throws RemoteException {

        if (claim.getClaimedBy() == null) {
            return "Claim user is required";
        }

        if (claim.getItem() == null) {
            return "Claim item is required";
        }

        if (claim.getProofDetails() == null || claim.getProofDetails().trim().length() < 10) {
            return "Proof details must be at least 10 characters";
        }

        Item item = itemDao.findItemById(claim.getItem().getItemId());

        if (item == null) {
            return "Item not found";
        }

        if ("RETURNED".equalsIgnoreCase(item.getStatus())) {
            return "This item has already been returned";
        }

        claim.setClaimDate(new Date());
        claim.setClaimStatus("PENDING");

        claimDao.saveClaim(claim);

        return "Claim submitted successfully";
    }

    @Override
    public String approveClaim(Integer claimId) throws RemoteException {

        Claim claim = claimDao.findClaimById(claimId);

        if (claim == null) {
            return "Claim not found";
        }

        claim.setClaimStatus("APPROVED");
        claimDao.updateClaim(claim);

        Item item = claim.getItem();
        item.setStatus("CLAIMED");
        itemDao.updateItem(item);

        return "Claim approved successfully";
    }

    @Override
    public String rejectClaim(Integer claimId) throws RemoteException {

        Claim claim = claimDao.findClaimById(claimId);

        if (claim == null) {
            return "Claim not found";
        }

        claim.setClaimStatus("REJECTED");
        claimDao.updateClaim(claim);

        return "Claim rejected successfully";
    }

    @Override
    public Claim getClaimById(Integer claimId) throws RemoteException {
        return claimDao.findClaimById(claimId);
    }

    @Override
    public List<Claim> getAllClaims() throws RemoteException {

    List<Claim> originalClaims = claimDao.findAllClaims();
    List<Claim> safeClaims = new java.util.ArrayList<>();

    for (Claim claim : originalClaims) {

        Claim safeClaim = new Claim();
        safeClaim.setClaimId(claim.getClaimId());
        safeClaim.setClaimDate(claim.getClaimDate());
        safeClaim.setProofDetails(claim.getProofDetails());
        safeClaim.setClaimStatus(claim.getClaimStatus());

        model.Item safeItem = new model.Item();
        safeItem.setItemId(claim.getItem().getItemId());
        safeItem.setItemName(claim.getItem().getItemName());
        safeClaim.setItem(safeItem);

        model.User safeUser = new model.User();
        safeUser.setUserId(claim.getClaimedBy().getUserId());
        safeUser.setFullName(claim.getClaimedBy().getFullName());
        safeClaim.setClaimedBy(safeUser);

        safeClaims.add(safeClaim);
    }

    return safeClaims;
    }

    @Override
public List<Claim> getClaimsByStatus(String status) throws RemoteException {

    List<Claim> originalClaims = claimDao.findClaimsByStatus(status);
    List<Claim> safeClaims = new java.util.ArrayList<>();

    for (Claim claim : originalClaims) {

        Claim safeClaim = new Claim();
        safeClaim.setClaimId(claim.getClaimId());
        safeClaim.setClaimDate(claim.getClaimDate());
        safeClaim.setProofDetails(claim.getProofDetails());
        safeClaim.setClaimStatus(claim.getClaimStatus());

        model.Item safeItem = new model.Item();
        safeItem.setItemId(claim.getItem().getItemId());
        safeItem.setItemName(claim.getItem().getItemName());
        safeClaim.setItem(safeItem);

        model.User safeUser = new model.User();
        safeUser.setUserId(claim.getClaimedBy().getUserId());
        safeUser.setFullName(claim.getClaimedBy().getFullName());
        safeClaim.setClaimedBy(safeUser);

        safeClaims.add(safeClaim);
    }

    return safeClaims;
    }
}
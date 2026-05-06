package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Claim;

/**
 *
 * @author Tessy
 */

public interface ClaimService extends Remote {

    String submitClaim(Claim claim) throws RemoteException;

    String approveClaim(Integer claimId) throws RemoteException;

    String rejectClaim(Integer claimId) throws RemoteException;

    Claim getClaimById(Integer claimId) throws RemoteException;

    List<Claim> getAllClaims() throws RemoteException;

    List<Claim> getClaimsByStatus(String status) throws RemoteException;
}
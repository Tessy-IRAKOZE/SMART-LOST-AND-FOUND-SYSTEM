package model;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Tessy
 */

public class Claim implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer claimId;
    private Date claimDate;
    private String proofDetails;
    private String claimStatus;
    private User claimedBy;
    private Item item;
    private Notification notification;

    public Claim() {
    }

    public Claim(Date claimDate, String proofDetails, String claimStatus, User claimedBy, Item item) {
        this.claimDate = claimDate;
        this.proofDetails = proofDetails;
        this.claimStatus = claimStatus;
        this.claimedBy = claimedBy;
        this.item = item;
    }

    public Integer getClaimId() {
        return claimId;
    }

    public void setClaimId(Integer claimId) {
        this.claimId = claimId;
    }

    public Date getClaimDate() {
        return claimDate;
    }

    public void setClaimDate(Date claimDate) {
        this.claimDate = claimDate;
    }

    public String getProofDetails() {
        return proofDetails;
    }

    public void setProofDetails(String proofDetails) {
        this.proofDetails = proofDetails;
    }

    public String getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(String claimStatus) {
        this.claimStatus = claimStatus;
    }

    public User getClaimedBy() {
        return claimedBy;
    }

    public void setClaimedBy(User claimedBy) {
        this.claimedBy = claimedBy;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Notification getNotification() {
        return notification;
    }

    public void setNotification(Notification notification) {
        this.notification = notification;
    }
}
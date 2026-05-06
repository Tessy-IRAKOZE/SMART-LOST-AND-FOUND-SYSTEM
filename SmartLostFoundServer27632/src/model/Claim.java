package model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

/**
 *
 * @author Tessy
 */

@Entity
@Table(name = "claims")
public class Claim implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "claim_id")
    private Integer claimId;

    @Temporal(TemporalType.DATE)
    @Column(name = "claim_date")
    private Date claimDate;

    @Column(name = "proof_details", nullable = false)
    private String proofDetails;

    @Column(name = "claim_status", nullable = false)
    private String claimStatus;
    // PENDING, APPROVED, REJECTED

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User claimedBy;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;

    @OneToOne(mappedBy = "claim", cascade = CascadeType.ALL)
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
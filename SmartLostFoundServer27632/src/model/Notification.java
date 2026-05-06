package model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

/**
 *
 * @author Tessy
 */

@Entity
@Table(name = "notifications")
public class Notification implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notification_id")
    private Integer notificationId;

    @Column(name = "otp_code", nullable = false)
    private String otpCode;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "notification_status", nullable = false)
    private String notificationStatus;
    // SENT, VERIFIED, EXPIRED

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt;

    @OneToOne
    @JoinColumn(name = "claim_id", unique = true)
    private Claim claim;

    public Notification() {
    }

    public Notification(String otpCode, String message, String notificationStatus, Date createdAt, Claim claim) {
        this.otpCode = otpCode;
        this.message = message;
        this.notificationStatus = notificationStatus;
        this.createdAt = createdAt;
        this.claim = claim;
    }

    public Integer getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Integer notificationId) {
        this.notificationId = notificationId;
    }

    public String getOtpCode() {
        return otpCode;
    }

    public void setOtpCode(String otpCode) {
        this.otpCode = otpCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getNotificationStatus() {
        return notificationStatus;
    }

    public void setNotificationStatus(String notificationStatus) {
        this.notificationStatus = notificationStatus;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Claim getClaim() {
        return claim;
    }

    public void setClaim(Claim claim) {
        this.claim = claim;
    }
}
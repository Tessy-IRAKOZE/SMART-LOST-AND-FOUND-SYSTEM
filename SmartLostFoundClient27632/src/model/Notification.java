package model;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Tessy
 */

public class Notification implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer notificationId;
    private String otpCode;
    private String message;
    private String notificationStatus;
    private Date createdAt;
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
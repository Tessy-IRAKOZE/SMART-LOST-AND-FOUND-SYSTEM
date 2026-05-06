package model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Tessy
 */

public class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer itemId;
    private String itemName;
    private String description;
    private String location;
    private Date dateReported;
    private String itemType;
    private String status;
    private User reportedBy;
    private Category category;
    private Set<Claim> claims = new HashSet<>();

    public Item() {
    }

    public Item(String itemName, String description, String location, Date dateReported,
                String itemType, String status, User reportedBy, Category category) {
        this.itemName = itemName;
        this.description = description;
        this.location = location;
        this.dateReported = dateReported;
        this.itemType = itemType;
        this.status = status;
        this.reportedBy = reportedBy;
        this.category = category;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getDateReported() {
        return dateReported;
    }

    public void setDateReported(Date dateReported) {
        this.dateReported = dateReported;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getReportedBy() {
        return reportedBy;
    }

    public void setReportedBy(User reportedBy) {
        this.reportedBy = reportedBy;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Set<Claim> getClaims() {
        return claims;
    }

    public void setClaims(Set<Claim> claims) {
        this.claims = claims;
    }
}
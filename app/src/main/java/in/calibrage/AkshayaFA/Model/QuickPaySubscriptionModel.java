package in.calibrage.AkshayaFA.Model;

public class QuickPaySubscriptionModel {
//    public int id;
//    public String farmerCode;
//    public String farmerName;
//    public String contactNumber;
//    public int planId;
//    public String planName;
//    public int validityDays;
//    public String expiryDate;
//    public double costPerMetricTon;
//    public boolean isActive;
//    public int createdByUserId;
//    public String createdByUser;
//    public String createdDate;
//    public int updatedByUserId;
//    public String updatedByUser;
//    public String updatedDate;

    private Integer id;
    private String farmerCode;
    private String farmerName;
    private String contactNumber;
    private Integer planId;
    private String planName;
    private Integer validityDays;
    private String expiryDate;
    private Double costPerMetricTon;
    private Boolean isActive;
    private Integer createdByUserId;
    private String createdByUser;
    private String createdDate;
    private Integer updatedByUserId;
    private String updatedByUser;
    private String updatedDate;

    public QuickPaySubscriptionModel() { }

    public QuickPaySubscriptionModel(Integer id, String farmerCode, String farmerName, String contactNumber, Integer planId, String planName, Integer validityDays, String expiryDate, Double costPerMetricTon, Boolean isActive, Integer createdByUserId, String createdByUser, String createdDate, Integer updatedByUserId, String updatedByUser, String updatedDate) {
        this.id = id;
        this.farmerCode = farmerCode;
        this.farmerName = farmerName;
        this.contactNumber = contactNumber;
        this.planId = planId;
        this.planName = planName;
        this.validityDays = validityDays;
        this.expiryDate = expiryDate;
        this.costPerMetricTon = costPerMetricTon;
        this.isActive = isActive;
        this.createdByUserId = createdByUserId;
        this.createdByUser = createdByUser;
        this.createdDate = createdDate;
        this.updatedByUserId = updatedByUserId;
        this.updatedByUser = updatedByUser;
        this.updatedDate = updatedDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFarmerCode() {
        return farmerCode;
    }

    public void setFarmerCode(String farmerCode) {
        this.farmerCode = farmerCode;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public Integer getPlanId() {
        return planId;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public Integer getValidityDays() {
        return validityDays;
    }

    public void setValidityDays(Integer validityDays) {
        this.validityDays = validityDays;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Double getCostPerMetricTon() {
        return costPerMetricTon;
    }

    public void setCostPerMetricTon(Double costPerMetricTon) {
        this.costPerMetricTon = costPerMetricTon;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Integer getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(Integer createdByUserId) {
        this.createdByUserId = createdByUserId;
    }

    public String getCreatedByUser() {
        return createdByUser;
    }

    public void setCreatedByUser(String createdByUser) {
        this.createdByUser = createdByUser;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public Integer getUpdatedByUserId() {
        return updatedByUserId;
    }

    public void setUpdatedByUserId(Integer updatedByUserId) {
        this.updatedByUserId = updatedByUserId;
    }

    public String getUpdatedByUser() {
        return updatedByUser;
    }

    public void setUpdatedByUser(String updatedByUser) {
        this.updatedByUser = updatedByUser;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(String updatedDate) {
        this.updatedDate = updatedDate;
    }
}


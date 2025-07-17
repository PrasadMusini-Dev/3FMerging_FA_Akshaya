package in.calibrage.AkshayaFA.Model;

public class MembershipPlan {
//    public int id;
//    public String planName;
//    public int validityDays;
//    public double costPerMetricTon;

    private Integer id;
    private String planName;
    private Integer validityDays;
    private Double costPerMetricTon;
    private Boolean isActive;
    private Integer createdByUserId;
    private String createdDate;
    private String createdByUser;
    private Integer updatedByUserId;
    private String updatedDate;
    private String updatedByUser;

    public MembershipPlan() {
    }

    public MembershipPlan(Integer id, String planName, Integer validityDays, Double costPerMetricTon, Boolean isActive, Integer createdByUserId, String createdDate, String createdByUser, Integer updatedByUserId, String updatedDate, String updatedByUser) {
        this.id = id;
        this.planName = planName;
        this.validityDays = validityDays;
        this.costPerMetricTon = costPerMetricTon;
        this.isActive = isActive;
        this.createdByUserId = createdByUserId;
        this.createdDate = createdDate;
        this.createdByUser = createdByUser;
        this.updatedByUserId = updatedByUserId;
        this.updatedDate = updatedDate;
        this.updatedByUser = updatedByUser;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Double getCostPerMetricTon() {
        return costPerMetricTon;
    }

    public void setCostPerMetricTon(Double costPerMetricTon) {
        this.costPerMetricTon = costPerMetricTon;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }

    public Integer getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(Integer createdByUserId) {
        this.createdByUserId = createdByUserId;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedByUser() {
        return createdByUser;
    }

    public void setCreatedByUser(String createdByUser) {
        this.createdByUser = createdByUser;
    }

    public Integer getUpdatedByUserId() {
        return updatedByUserId;
    }

    public void setUpdatedByUserId(Integer updatedByUserId) {
        this.updatedByUserId = updatedByUserId;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(String updatedDate) {
        this.updatedDate = updatedDate;
    }

    public String getUpdatedByUser() {
        return updatedByUser;
    }

    public void setUpdatedByUser(String updatedByUser) {
        this.updatedByUser = updatedByUser;
    }
}

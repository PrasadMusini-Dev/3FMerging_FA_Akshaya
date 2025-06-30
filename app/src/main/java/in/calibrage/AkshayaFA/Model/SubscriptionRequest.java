package in.calibrage.AkshayaFA.Model;
public class SubscriptionRequest {
    private Integer id;
    private String farmerCode;
    private int planId;
    private int validityDays;
    private double costPerMetricTon;
    private boolean isActive;
    private int createdByUserId;
    private String createdDate;
    private int updatedByUserId;
    private String updatedDate;

    // Getters and setters
    public void setId(Integer id) { this.id = id; }
    public void setFarmerCode(String farmerCode) { this.farmerCode = farmerCode; }
    public void setPlanId(int planId) { this.planId = planId; }
    public void setValidityDays(int validityDays) { this.validityDays = validityDays; }
    public void setCostPerMetricTon(double costPerMetricTon) { this.costPerMetricTon = costPerMetricTon; }
    public void setIsActive(boolean isActive) { this.isActive = isActive; }
    public void setCreatedByUserId(int createdByUserId) { this.createdByUserId = createdByUserId; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }
    public void setUpdatedByUserId(int updatedByUserId) { this.updatedByUserId = updatedByUserId; }
    public void setUpdatedDate(String updatedDate) { this.updatedDate = updatedDate; }
}

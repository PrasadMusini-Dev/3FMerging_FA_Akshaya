package in.calibrage.AkshayaFA.Model;

public class TransportvendorRequest {

    private String farmerCode;
    private String farmerName;
    private String plotCode;
    private String plotVillage;
    private double palmArea;
    private boolean isFarmerRequest;
    private String yearofPlanting; // Consider using `LocalDate` or `Date` if parsing required
    private int clusterId;
    private String stateCode;
    private String stateName;
    private String expectedQuantity;
    private String preferredDate;
    private boolean isActive;
    private Integer createdByUserId; // Nullable
    private String createdDate;
    private Integer updatedByUserId; // Nullable
    private String updatedDate;

    // Getters and Setters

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

    public String getPlotCode() {
        return plotCode;
    }

    public void setPlotCode(String plotCode) {
        this.plotCode = plotCode;
    }

    public String getPlotVillage() {
        return plotVillage;
    }

    public void setPlotVillage(String plotVillage) {
        this.plotVillage = plotVillage;
    }

    public double getPalmArea() {
        return palmArea;
    }

    public void setPalmArea(double palmArea) {
        this.palmArea = palmArea;
    }

    public boolean isFarmerRequest() {
        return isFarmerRequest;
    }

    public void setFarmerRequest(boolean farmerRequest) {
        isFarmerRequest = farmerRequest;
    }

    public String getYearofPlanting() {
        return yearofPlanting;
    }

    public void setYearofPlanting(String yearofPlanting) {
        this.yearofPlanting = yearofPlanting;
    }

    public int getClusterId() {
        return clusterId;
    }

    public void setClusterId(int clusterId) {
        this.clusterId = clusterId;
    }

    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public String getExpectedQuantity() {
        return expectedQuantity;
    }

    public void setExpectedQuantity(String expectedQuantity) {
        this.expectedQuantity = expectedQuantity;
    }

    public String getPreferredDate() {
        return preferredDate;
    }

    public void setPreferredDate(String preferredDate) {
        this.preferredDate = preferredDate;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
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
}

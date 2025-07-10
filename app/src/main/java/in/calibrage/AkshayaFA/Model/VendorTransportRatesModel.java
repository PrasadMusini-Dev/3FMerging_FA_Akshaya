package in.calibrage.AkshayaFA.Model;

public class VendorTransportRatesModel {

    private Integer id;
    private Integer zoneId;
    private Double requestRate;
    private Double rate;
    private Double conveyanceFee;
    private Boolean isActive;
    private Integer createdByUserId;
    private String createdDate; // Use String if not parsing to a Date object

    // Constructor
    public VendorTransportRatesModel(Integer id, Integer zoneId, Double requestRate, Double rate, Double conveyanceFee, Boolean isActive, Integer createdByUserId, String createdDate) {
        this.id = id;
        this.zoneId = zoneId;
        this.requestRate = requestRate;
        this.rate = rate;
        this.conveyanceFee = conveyanceFee;
        this.isActive = isActive;
        this.createdByUserId = createdByUserId;
        this.createdDate = createdDate;
    }

    // Default constructor
    public VendorTransportRatesModel() {
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getZoneId() {
        return zoneId;
    }

    public void setZoneId(Integer zoneId) {
        this.zoneId = zoneId;
    }

    public Double getRequestRate() {
        return requestRate;
    }

    public void setRequestRate(Double requestRate) {
        this.requestRate = requestRate;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public Double getConveyanceFee() {
        return conveyanceFee;
    }

    public void setConveyanceFee(Double conveyanceFee) {
        this.conveyanceFee = conveyanceFee;
    }

    public Boolean isActive() {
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

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
}

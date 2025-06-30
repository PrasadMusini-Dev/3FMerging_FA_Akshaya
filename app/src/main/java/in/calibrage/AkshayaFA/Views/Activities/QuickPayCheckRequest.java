package in.calibrage.AkshayaFA.Views.Activities;

public class QuickPayCheckRequest {
    private String farmerCode;
    private String fromDate = null;
    private String toDate = null;

    public QuickPayCheckRequest(String farmerCode) {
        this.farmerCode = farmerCode;
    }
}

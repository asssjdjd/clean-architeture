package application.dto.request;

public class FinancialReportRequest {
    private String startDate;
    private String endDate;
    private String currentCode;

    public FinancialReportRequest(String startDate, String endDate, String currentCode) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.currentCode = currentCode;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getCurrentCode() {
        return currentCode;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setCurrentCode(String currentCode) {
        this.currentCode = currentCode;
    }
}

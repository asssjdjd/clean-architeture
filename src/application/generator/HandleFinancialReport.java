package application.generator;

import application.dto.request.FinancialReportRequest;

public interface HandleFinancialReport {

    public void getFinancialReport(FinancialReportRequest financialReportRequest);
}

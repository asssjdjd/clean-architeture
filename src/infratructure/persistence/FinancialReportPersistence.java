package infratructure.persistence;

import domain.model.FinancialReport;
import domain.repository.FinancialReportRepository;

public class FinancialReportPersistence implements FinancialReportRepository {
    @Override
    public FinancialReport getData(String startDate,String endDate,String currentCode) {
        String sql = "select * from FinancialReport where startDate = "
                + startDate + ";endDate = " + endDate + "; currentCode = " +currentCode + ";";
        // data giả
        // giả sử sql luôn đúng để lấy dữ liệu
        FinancialReport financialReport = new FinancialReport();
        financialReport.setCost(1500.0);
        financialReport.setProfit(-500.0);
        financialReport.setRevenue(1000.0);
        financialReport.setCreatedAt("2026-01-12T10:00:00Z");

        return financialReport;
    }

}

package domain.repository;

import domain.model.FinancialReport;

public interface FinancialReportRepository {

    public FinancialReport getData(String startDate,String endDate,String currentCode);
}

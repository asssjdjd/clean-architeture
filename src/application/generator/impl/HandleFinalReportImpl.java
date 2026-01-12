package application.generator.impl;

import application.dto.request.FinancialReportRequest;
import application.dto.response.FinancialReportReponse;
import application.generator.HandleFinancialReport;
import application.generator.PresentFinancialReport;
import domain.model.FinancialReport;
import domain.repository.FinancialReportRepository;

public class HandleFinalReportImpl implements HandleFinancialReport {

    private final FinancialReportRepository reportRepository;
    private final PresentFinancialReport presenter;

    public HandleFinalReportImpl(FinancialReportRepository reportRepository, PresentFinancialReport presenter) {
        this.presenter = presenter;
        this.reportRepository = reportRepository;
    }

    @Override
    public void getFinancialReport(FinancialReportRequest financialReportRequest) {

        FinancialReport financialReport = reportRepository
                .getData(financialReportRequest.getStartDate(),
                        financialReportRequest.getEndDate(),
                        financialReportRequest.getCurrentCode());
        // response
        FinancialReportReponse financialReportReponse = new FinancialReportReponse();
        financialReportReponse.setCost(financialReport.getCost());
        financialReportReponse.setGeneratedAt(financialReport.getCreatedAt());
        financialReportReponse.setProfit(financialReport.getProfit());
        financialReportReponse.setRevenue(financialReport.getRevenue());
        financialReportReponse.setLoss(true);

        presenter.presenterFinancialReport(financialReportReponse);
    }
}

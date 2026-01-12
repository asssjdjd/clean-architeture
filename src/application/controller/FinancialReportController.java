package application.controller;


import application.dto.request.FinancialReportRequest;
import application.dto.response.FinancialReportReponse;
import application.generator.FinancialReportFactory;
import application.generator.HandleFinancialReport;
import application.generator.factory.FinancialReportProcesser;
import application.generator.impl.HandleFinalReportImpl;
import infratructure.presenter.PrintPresenterFactory;
import infratructure.presenter.ScreenPresenterFactory;

public class FinancialReportController {

    private final HandleFinancialReport interactor; // Chỉ biết Input Boundary

    public FinancialReportController(HandleFinancialReport interactor) {
        this.interactor = interactor;
    }

    public void handleFinancialReport(String startDate, String endDate, String currentCode)  {
        FinancialReportRequest request = new FinancialReportRequest(startDate, endDate, currentCode);

        // 2. Gọi Interactor và quên luôn (Fire and Forget)
        interactor.getFinancialReport(request);

    }
}

package infratructure.presenter;

import application.dto.response.FinancialReportReponse;
import application.generator.PresentFinancialReport;

public class ScreenPresenter implements PresentFinancialReport {
    @Override
    public void presenterFinancialReport(FinancialReportReponse dataResponse) {
        System.out.println("[ScreenPresenter] : FinancialReport has cost is : " +  dataResponse.getCost());
        System.out.println("[ScreenPresenter] : FinancialReport has profit is : " +  dataResponse.getProfit());
        System.out.println("[ScreenPresenter] : FinancialReport has revenue is : " +  dataResponse.getRevenue());
        System.out.println("[ScreenPresenter] : FinancialReport has loss is : " +  dataResponse.isLoss());
        System.out.println("[ScreenPresenter] : FinancialReport has generatedAt is : " +  dataResponse.getGeneratedAt());
    }
}

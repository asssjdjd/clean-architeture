package infratructure.presenter;

import application.dto.response.FinancialReportReponse;
import application.generator.PresentFinancialReport;

public class PrintPresenter implements PresentFinancialReport {
    @Override
    public void presenterFinancialReport(FinancialReportReponse dataResponse) {
        System.out.println("[PrintPresenter] : FinancialReport has cost is : " +  dataResponse.getCost());
        System.out.println("[PrintPresenter] : FinancialReport has profit is : " +  dataResponse.getProfit());
        System.out.println("[PrintPresenter] : FinancialReport has revenue is : " +  dataResponse.getRevenue());
        System.out.println("[PrintPresenter] : FinancialReport has loss is : " +  dataResponse.isLoss());
        System.out.println("[PrintPresenter] : FinancialReport has generatedAt is : " +  dataResponse.getGeneratedAt());
    }
}

package infratructure.presenter;

import application.generator.FinancialReportFactory;
import application.generator.PresentFinancialReport;

public class PrintPresenterFactory implements FinancialReportFactory {
    @Override
    public PresentFinancialReport createPresentFinancialReport() {
        return new PrintPresenter();
    }
}

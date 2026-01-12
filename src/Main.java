import application.controller.FinancialReportController;
import application.generator.HandleFinancialReport;
import application.generator.PresentFinancialReport;
import application.generator.impl.HandleFinalReportImpl;
import domain.repository.FinancialReportRepository;
import infratructure.persistence.FinancialReportPersistence;
import infratructure.presenter.PrintPresenter;
import infratructure.presenter.ScreenPresenter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Case 1: Muốn hiện lên màn hình (Screen)
        System.out.println("--- CASE 1: SCREEN ---");
        FinancialReportRepository repo = new FinancialReportPersistence(); // Tạo DB
        PresentFinancialReport screenPresenter = new ScreenPresenter();    // Tạo Output Screen

        // Tiêm DB và Presenter vào Interactor
        HandleFinancialReport useCaseScreen = new HandleFinalReportImpl(repo, screenPresenter);

        // Tiêm Interactor vào Controller
        FinancialReportController controllerScreen = new FinancialReportController(useCaseScreen);

        controllerScreen.handleFinancialReport("01/01/2026", "31/01/2026", "USD");


        // Case 2: Muốn in ra giấy (Print) - Tái sử dụng logic, chỉ thay cái "Bóng đèn"
        System.out.println("\n--- CASE 2: PRINT ---");
        PresentFinancialReport printPresenter = new PrintPresenter();      // Tạo Output Print

        // Tạo Interactor mới với Output mới (nhưng Logic Repo vẫn cũ)
        HandleFinancialReport useCasePrint = new HandleFinalReportImpl(repo, printPresenter);

        FinancialReportController controllerPrint = new FinancialReportController(useCasePrint);

        controllerPrint.handleFinancialReport("01/01/2026", "31/01/2026", "USD");
    }
}
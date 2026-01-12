package application.dto.response;

public class FinancialReportReponse {
    private double revenue;
    private double cost;
    private double profit;
    private boolean isLoss;
    private String generatedAt;

    public double getRevenue() {
        return revenue;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getProfit() {
        return profit;
    }

    public void setProfit(double profit) {
        this.profit = profit;
    }

    public boolean isLoss() {
        return isLoss;
    }

    public void setLoss(boolean loss) {
        isLoss = loss;
    }

    public String getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(String generatedAt) {
        this.generatedAt = generatedAt;
    }
}

package model;

public class Income {

    private int incomeId;
    private int userId;
    private String source;
    private double amount;
    private String date;

    public Income() {
    }

    public Income(
            int incomeId,
            int userId,
            String source,
            double amount,
            String date) {

        this.incomeId = incomeId;
        this.userId = userId;
        this.source = source;
        this.amount = amount;
        this.date = date;
    }

    public int getIncomeId() {
        return incomeId;
    }

    public void setIncomeId(int incomeId) {
        this.incomeId = incomeId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}

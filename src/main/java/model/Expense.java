package model;

public class Expense {

    private int expenseId;
    private int userId;
    private String category;
    private String description;
    private double amount;
    private String date;

    public Expense() {
    }

    public Expense(
            int expenseId,
            int userId,
            String category,
            String description,
            double amount,
            String date) {

        this.expenseId = expenseId;
        this.userId = userId;
        this.category = category;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public int getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(int expenseId) {
        this.expenseId = expenseId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

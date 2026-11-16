package service;

import model.Expense;
import model.Income;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportService {

    public double calculateTotalIncome(
            List<Income> incomes) {

        double total = 0;

        for (Income income : incomes) {
            total += income.getAmount();
        }

        return total;
    }

    public double calculateTotalExpenses(
            List<Expense> expenses) {

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }

    public double calculateBalance(
            double totalIncome,
            double totalExpenses) {

        return totalIncome - totalExpenses;
    }

    public Map<String, Double> calculateCategoryExpenses(
            List<Expense> expenses) {

        Map<String, Double> categoryTotals =
                new HashMap<>();

        for (Expense expense : expenses) {

            String category =
                    expense.getCategory();

            double currentAmount =
                    categoryTotals.getOrDefault(
                            category,
                            0.0
                    );

            categoryTotals.put(
                    category,
                    currentAmount + expense.getAmount()
            );
        }

        return categoryTotals;
    }

    public Map<String, Double> calculateMonthlyCategoryExpenses(
            List<Expense> expenses,
            String month) {

        Map<String, Double> categoryTotals =
                new HashMap<>();

        for (Expense expense : expenses) {

            if (expense.getDate() == null
                    || !expense.getDate().startsWith(month)) {
                continue;
            }

            String category =
                    expense.getCategory();

            double currentAmount =
                    categoryTotals.getOrDefault(
                            category,
                            0.0
                    );

            categoryTotals.put(
                    category,
                    currentAmount + expense.getAmount()
            );
        }

        return categoryTotals;
    }
}

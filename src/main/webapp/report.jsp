<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.User" %>
<%@ page import="model.Income" %>
<%@ page import="model.Expense" %>
<%@ page import="model.Budget" %>
<%@ page import="dao.IncomeDAO" %>
<%@ page import="dao.ExpenseDAO" %>
<%@ page import="dao.BudgetDAO" %>
<%@ page import="service.DataPath" %>
<%@ page import="service.ReportService" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.TreeMap" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String selectedMonth =
            request.getParameter("month");

    if (selectedMonth == null
            || selectedMonth.trim().isEmpty()) {

        selectedMonth = "2026-10";
    }

    IncomeDAO incomeDAO =
            new IncomeDAO(DataPath.getIncomesFile());

    ExpenseDAO expenseDAO =
            new ExpenseDAO(DataPath.getExpensesFile());

    BudgetDAO budgetDAO =
            new BudgetDAO(DataPath.getBudgetsFile());

    List<Income> incomes =
            incomeDAO.getIncomesByUser(user.getUserId());

    List<Expense> expenses =
            expenseDAO.getExpensesByUser(user.getUserId());

    List<Budget> budgets =
            budgetDAO.getBudgetsByUser(user.getUserId());

    ReportService reportService =
            new ReportService();

    double totalIncome =
            reportService.calculateTotalIncome(incomes);

    double totalExpenses =
            reportService.calculateTotalExpenses(expenses);

    double balance =
            reportService.calculateBalance(
                    totalIncome,
                    totalExpenses
            );

    Map<String, Double> categoryExpenses =
            new TreeMap<>(
                    reportService.calculateCategoryExpenses(
                            expenses
                    )
            );

    Map<String, Double> monthlyCategoryExpenses =
            new TreeMap<>(
                    reportService.calculateMonthlyCategoryExpenses(
                            expenses,
                            selectedMonth
                    )
            );
%>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>
        Financial Reports - Personal Finance Tracker
    </title>

    <link rel="stylesheet"
          href="css/report.css">

</head>

<body>

<div class="navbar">

    <h2>Personal Finance Tracker</h2>

    <div>

        <a href="dashboard.jsp">
            Dashboard
        </a>

        <a href="transaction.jsp">
            Transactions
        </a>

        <a href="report.jsp">
            Reports
        </a>

        <a href="logout">
            Logout
        </a>

    </div>

</div>

<div class="container">

    <div class="welcome">

        <h1>
            Financial Reports
        </h1>

        <p>
            Welcome,
            <strong><%= user.getUsername() %></strong>.
            Analyze your income, expenses, and budgets.
        </p>

    </div>

    <!-- Financial Summary -->

    <div class="section">

        <h2>
            Financial Summary
        </h2>

        <div class="summary">

            <div class="summary-card">

                <h3>
                    Total Income
                </h3>

                <div class="amount">
                    ₹<%= String.format(
                            "%.2f",
                            totalIncome
                    ) %>
                </div>

            </div>

            <div class="summary-card">

                <h3>
                    Total Expenses
                </h3>

                <div class="amount">
                    ₹<%= String.format(
                            "%.2f",
                            totalExpenses
                    ) %>
                </div>

            </div>

            <div class="summary-card">

                <h3>
                    Current Balance
                </h3>

                <div class="amount">
                    ₹<%= String.format(
                            "%.2f",
                            balance
                    ) %>
                </div>

            </div>

        </div>

    </div>

    <!-- Category-wise Expenses -->

    <div class="section">

        <h2>
            Category-wise Expense Report
        </h2>

        <%
            if (categoryExpenses.isEmpty()) {
        %>

            <p class="empty">
                No expense data available.
            </p>

        <%
            } else {
        %>

            <table>

                <tr>
                    <th>Category</th>
                    <th>Total Spent</th>
                </tr>

                <%
                    for (Map.Entry<String, Double> entry
                            : categoryExpenses.entrySet()) {
                %>

                    <tr>

                        <td>
                            <%= entry.getKey() %>
                        </td>

                        <td>
                            ₹<%= String.format(
                                    "%.2f",
                                    entry.getValue()
                            ) %>
                        </td>

                    </tr>

                <%
                    }
                %>

            </table>

        <%
            }
        %>

    </div>

    <!-- Budget vs Actual -->

    <div class="section">

        <h2>
            Budget vs Actual Spending
        </h2>

        <p>
            Select a month to compare your planned budget
            with your actual spending.
        </p>

        <form action="report.jsp" method="get">

            <div class="form-group">

                <label for="month">
                    Select Month
                </label>

                <input
                    type="month"
                    id="month"
                    name="month"
                    value="<%= selectedMonth %>"
                    required>

            </div>

            <button
                type="submit"
                class="btn">

                Generate Report

            </button>

        </form>

        <%
            boolean hasBudgetForMonth = false;

            for (Budget budget : budgets) {

                if (budget.getMonth().equals(selectedMonth)) {
                    hasBudgetForMonth = true;
                    break;
                }
            }

            if (!hasBudgetForMonth) {
        %>

            <div class="info">

                No budgets found for
                <strong><%= selectedMonth %></strong>.

            </div>

        <%
            } else {
        %>

            <table>

                <tr>

                    <th>Category</th>
                    <th>Budget</th>
                    <th>Actual Spent</th>
                    <th>Remaining</th>
                    <th>Status</th>

                </tr>

                <%
                    for (Budget budget : budgets) {

                        if (!budget.getMonth()
                                .equals(selectedMonth)) {
                            continue;
                        }

                        double actualSpent =
                                monthlyCategoryExpenses.getOrDefault(
                                        budget.getCategory(),
                                        0.0
                                );

                        double remaining =
                                budget.getAmount()
                                - actualSpent;

                        String status;

                        if (actualSpent > budget.getAmount()) {
                            status = "Over Budget";
                        } else {
                            status = "Within Budget";
                        }
                %>

                    <tr>

                        <td>
                            <%= budget.getCategory() %>
                        </td>

                        <td>
                            ₹<%= String.format(
                                    "%.2f",
                                    budget.getAmount()
                            ) %>
                        </td>

                        <td>
                            ₹<%= String.format(
                                    "%.2f",
                                    actualSpent
                            ) %>
                        </td>

                        <td>
                            ₹<%= String.format(
                                    "%.2f",
                                    remaining
                            ) %>
                        </td>

                        <td>

                            <%
                                if (status.equals("Over Budget")) {
                            %>

                                <span class="status-over">
                                    <%= status %>
                                </span>

                            <%
                                } else {
                            %>

                                <span class="status-within">
                                    <%= status %>
                                </span>

                            <%
                                }
                            %>

                        </td>

                    </tr>

                <%
                    }
                %>

            </table>

        <%
            }
        %>

    </div>

    <a href="dashboard.jsp"
       class="action-button">

        Back to Dashboard

    </a>

</div>

</body>
</html>
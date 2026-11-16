<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.User" %>
<%@ page import="model.Income" %>
<%@ page import="model.Expense" %>
<%@ page import="dao.IncomeDAO" %>
<%@ page import="dao.ExpenseDAO" %>
<%@ page import="service.DataPath" %>
<%@ page import="java.util.List" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    IncomeDAO incomeDAO =
            new IncomeDAO(DataPath.getIncomesFile());

    ExpenseDAO expenseDAO =
            new ExpenseDAO(DataPath.getExpensesFile());

    List<Income> incomes =
            incomeDAO.getIncomesByUser(user.getUserId());

    List<Expense> expenses =
            expenseDAO.getExpensesByUser(user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">

    <title>
        Transaction History - Personal Finance Tracker
    </title>

    <link rel="stylesheet"
          href="css/dashboard.css">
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
            Transaction History
        </h1>

        <p>
            Welcome,
            <strong><%= user.getUsername() %></strong>.
            View all your income and expense transactions below.
        </p>

    </div>

    <!-- Income Transactions -->

    <div class="section">

        <h2>
            Income Transactions
        </h2>

        <%
            if (incomes.isEmpty()) {
        %>

            <p class="empty">
                No income transactions found.
            </p>

        <%
            } else {
        %>

            <table>

                <tr>
                    <th>ID</th>
                    <th>Source</th>
                    <th>Amount</th>
                    <th>Date</th>
                </tr>

                <%
                    for (Income income : incomes) {
                %>

                    <tr>

                        <td>
                            <%= income.getIncomeId() %>
                        </td>

                        <td>
                            <%= income.getSource() %>
                        </td>

                        <td>
                            ₹<%= String.format(
                                    "%.2f",
                                    income.getAmount()
                            ) %>
                        </td>

                        <td>
                            <%= income.getDate() %>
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

    <!-- Expense Transactions -->

    <div class="section">

        <h2>
            Expense Transactions
        </h2>

        <%
            if (expenses.isEmpty()) {
        %>

            <p class="empty">
                No expense transactions found.
            </p>

        <%
            } else {
        %>

            <table>

                <tr>
                    <th>ID</th>
                    <th>Category</th>
                    <th>Description</th>
                    <th>Amount</th>
                    <th>Date</th>
                </tr>

                <%
                    for (Expense expense : expenses) {
                %>

                    <tr>

                        <td>
                            <%= expense.getExpenseId() %>
                        </td>

                        <td>
                            <%= expense.getCategory() %>
                        </td>

                        <td>
                            <%= expense.getDescription() %>
                        </td>

                        <td>
                            ₹<%= String.format(
                                    "%.2f",
                                    expense.getAmount()
                            ) %>
                        </td>

                        <td>
                            <%= expense.getDate() %>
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
package controller;

import dao.ExpenseDAO;
import model.Expense;
import model.User;
import service.DataPath;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/expense")
public class ExpenseServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        User user =
                (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }


        String category =
                request.getParameter("category");

        String description =
                request.getParameter("description");

        String amountParameter =
                request.getParameter("amount");

        String date =
                request.getParameter("date");


        // Validate input

        if (category == null
                || category.trim().isEmpty()
                || description == null
                || description.trim().isEmpty()
                || amountParameter == null
                || amountParameter.trim().isEmpty()
                || date == null
                || date.trim().isEmpty()) {

            request.setAttribute(
                    "error",
                    "Please enter valid expense details."
            );

            request.getRequestDispatcher(
                    "expense.jsp"
            ).forward(request, response);

            return;
        }


        double amount;

        try {

            amount =
                    Double.parseDouble(
                            amountParameter
                    );

        } catch (NumberFormatException e) {

            request.setAttribute(
                    "error",
                    "Please enter a valid amount."
            );

            request.getRequestDispatcher(
                    "expense.jsp"
            ).forward(request, response);

            return;
        }


        if (amount <= 0) {

            request.setAttribute(
                    "error",
                    "Amount must be greater than zero."
            );

            request.getRequestDispatcher(
                    "expense.jsp"
            ).forward(request, response);

            return;
        }


        ExpenseDAO expenseDAO =
                new ExpenseDAO(
                        DataPath.getExpensesFile()
                );


        Expense expense =
                new Expense(
                        0,
                        user.getUserId(),
                        category.trim(),
                        description.trim(),
                        amount,
                        date
                );


        boolean added =
                expenseDAO.addExpense(expense);


        if (added) {

            response.sendRedirect(
                    "dashboard.jsp"
            );

        } else {

            request.setAttribute(
                    "error",
                    "This expense record already exists."
            );

            request.getRequestDispatcher(
                    "expense.jsp"
            ).forward(
                    request,
                    response
            );
        }
    }
}
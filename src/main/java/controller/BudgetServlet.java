package controller;

import dao.BudgetDAO;
import model.Budget;
import model.User;
import service.DataPath;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/budget")
public class BudgetServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user =
                (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String category =
                request.getParameter("category");

        double amount =
                Double.parseDouble(
                        request.getParameter("amount")
                );

        String month =
                request.getParameter("month");

        if (category == null
                || category.trim().isEmpty()
                || amount < 0
                || month == null
                || month.trim().isEmpty()) {

            request.setAttribute(
                    "error",
                    "Please enter valid budget details."
            );

            request.getRequestDispatcher(
                    "budget.jsp"
            ).forward(request, response);

            return;
        }

        BudgetDAO budgetDAO =
                new BudgetDAO(
                        DataPath.getBudgetsFile()
                );

        Budget budget =
                new Budget(
                        0,
                        user.getUserId(),
                        category.trim(),
                        amount,
                        month
                );

        boolean saved =
                budgetDAO.addOrUpdateBudget(budget);

        if (saved) {

            response.sendRedirect("budget.jsp");

        } else {

            request.setAttribute(
                    "error",
                    "Unable to save budget."
            );

            request.getRequestDispatcher(
                    "budget.jsp"
            ).forward(request, response);
        }
    }
}

package controller;

import dao.IncomeDAO;
import model.Income;
import model.User;
import service.DataPath;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/income")
public class IncomeServlet extends HttpServlet {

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

        String source =
                request.getParameter("source");

        String amountParameter =
                request.getParameter("amount");

        String date =
                request.getParameter("date");


        // Validate input

        if (source == null
                || source.trim().isEmpty()
                || amountParameter == null
                || amountParameter.trim().isEmpty()
                || date == null
                || date.trim().isEmpty()) {

            request.setAttribute(
                    "error",
                    "Please enter valid income details."
            );

            request.getRequestDispatcher(
                    "income.jsp"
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
                    "income.jsp"
            ).forward(request, response);

            return;
        }


        if (amount <= 0) {

            request.setAttribute(
                    "error",
                    "Amount must be greater than zero."
            );

            request.getRequestDispatcher(
                    "income.jsp"
            ).forward(request, response);

            return;
        }


        IncomeDAO incomeDAO =
                new IncomeDAO(
                        DataPath.getIncomesFile()
                );


        Income income =
                new Income(
                        0,
                        user.getUserId(),
                        source.trim(),
                        amount,
                        date
                );


        boolean added =
                incomeDAO.addIncome(income);


        if (added) {

            response.sendRedirect(
                    "dashboard.jsp"
            );

        } else {

            request.setAttribute(
                    "error",
                    "This income record already exists."
            );

            request.getRequestDispatcher(
                    "income.jsp"
            ).forward(
                    request,
                    response
            );
        }
    }
}

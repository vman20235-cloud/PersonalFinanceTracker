package middleware;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter({
        "/dashboard.jsp",
        "/income.jsp",
        "/expense.jsp",
        "/transaction.jsp",
        "/categories.jsp",
        "/budget.jsp",
        "/report.jsp"
})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        HttpServletResponse httpResponse =
                (HttpServletResponse) response;

        HttpSession session =
                httpRequest.getSession(false);

        boolean loggedIn =
                session != null
                && session.getAttribute("user") != null;

        if (loggedIn) {

            httpResponse.setHeader(
                    "Cache-Control",
                    "no-cache, no-store, must-revalidate"
            );

            httpResponse.setHeader(
                    "Pragma",
                    "no-cache"
            );

            httpResponse.setDateHeader(
                    "Expires",
                    0
            );

            chain.doFilter(
                    request,
                    response
            );

        } else {

            httpResponse.sendRedirect(
                    "login.jsp"
            );
        }
    }
}

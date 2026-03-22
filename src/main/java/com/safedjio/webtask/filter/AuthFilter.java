package com.safedjio.webtask.filter;

import com.safedjio.webtask.entity.User;
import com.safedjio.webtask.util.RequestParameter;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Set;

@WebFilter("/controller")
public class AuthFilter implements Filter {

    private static final Set<String> PUBLIC_COMMANDS = Set.of(
        "LOGIN", "LOGOUT", "REGISTER", "DEFAULT", "SHOW_ITEMS", "SHOW_ITEM_DETAIL"
    );

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest  httpReq  = (HttpServletRequest)  req;
        HttpServletResponse httpResp = (HttpServletResponse) resp;

        String command = httpReq.getParameter(RequestParameter.COMMAND);
        if (command == null) command = "DEFAULT";
        command = command.toUpperCase();

        if (PUBLIC_COMMANDS.contains(command)) {
            chain.doFilter(req, resp);
            return;
        }

        HttpSession session = httpReq.getSession(false);
        User user = (session != null) ? (User) session.getAttribute(RequestParameter.SESSION_USER) : null;

        if (user == null) {
            httpResp.sendRedirect(httpReq.getContextPath() + "/controller?command=LOGIN");
            return;
        }

        chain.doFilter(req, resp);
    }
}

package com.safedjio.javacoreweb.command.impl;

import com.safedjio.javacoreweb.command.Command;
import com.safedjio.javacoreweb.service.UserService;
import com.safedjio.javacoreweb.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;

public class LogginCommand implements Command {


    @Override
    public String execute(HttpServletRequest request) {
        String login = request.getParameter("login");
        String password = request.getParameter("pass");
        UserService userService = UserServiceImpl.getInstance();
        String page;
        if (userService.authenticate(login, password)) {
            request.setAttribute("user", login);
            page = "pages/main.jsp";
        }else {
            request.setAttribute("login_msg", "Wrong login or password");
            page = "index.jsp";
        }
        return page;
    }
}

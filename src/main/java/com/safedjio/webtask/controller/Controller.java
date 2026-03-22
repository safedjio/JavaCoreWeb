package com.safedjio.webtask.controller;

import com.safedjio.webtask.command.Command;
import com.safedjio.webtask.command.CommandType;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.util.RequestParameter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

@WebServlet("/controller")
public class Controller extends HttpServlet {

    private static final Logger logger = LogManager.getLogger(Controller.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        process(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        process(req, resp);
    }

    private void process(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String commandName = req.getParameter(RequestParameter.COMMAND);
        Command command;
        try {
            command = CommandType.valueOf(commandName != null ? commandName.toUpperCase() : "DEFAULT").getCommand();
        } catch (IllegalArgumentException e) {
            command = CommandType.DEFAULT.getCommand();
        }
        try {
            String page = command.execute(req, resp);
            if (page != null) {
                if (page.startsWith("redirect:")) {
                    resp.sendRedirect(req.getContextPath() + page.substring("redirect:".length()));
                } else {
                    req.getRequestDispatcher(page).forward(req, resp);
                }
            }
        } catch (ServiceException e) {
            logger.error("ServiceException in controller command={}", commandName, e);
            req.setAttribute(RequestParameter.ATTR_ERROR, "Произошла ошибка: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/common/error.jsp").forward(req, resp);
        }
    }
}

package com.safedjio.webtask.command.impl;

import com.safedjio.webtask.command.Command;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.service.UserService;
import com.safedjio.webtask.service.impl.UserServiceImpl;
import com.safedjio.webtask.util.PagePath;
import com.safedjio.webtask.util.RequestParameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RegisterCommand implements Command {
    private static final Logger logger = LogManager.getLogger(RegisterCommand.class);
    private final UserService userService = new UserServiceImpl();

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServiceException {
        String username = req.getParameter(RequestParameter.USERNAME);
        String email    = req.getParameter(RequestParameter.EMAIL);
        String password = req.getParameter(RequestParameter.PASSWORD);
        try {
            userService.register(username, email, password);
            logger.info("User registered: {}", username);
            return "redirect:/controller?command=LOGIN&registered=true";
        } catch (ServiceException e) {
            req.setAttribute(RequestParameter.ATTR_ERROR, e.getMessage());
            return PagePath.REGISTER;
        }
    }
}

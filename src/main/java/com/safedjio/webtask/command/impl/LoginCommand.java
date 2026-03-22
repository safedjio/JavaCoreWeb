package com.safedjio.webtask.command.impl;

import com.safedjio.webtask.command.Command;
import com.safedjio.webtask.entity.User;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.service.UserService;
import com.safedjio.webtask.service.impl.UserServiceImpl;
import com.safedjio.webtask.util.PagePath;
import com.safedjio.webtask.util.RequestParameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Optional;

public class LoginCommand implements Command {

    private static final Logger logger = LogManager.getLogger(LoginCommand.class);
    private final UserService userService = new UserServiceImpl();

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServiceException {
        String username = req.getParameter(RequestParameter.USERNAME);
        String password = req.getParameter(RequestParameter.PASSWORD);
        Optional<User> optUser = userService.login(username, password);
        if (optUser.isEmpty()) {
            req.setAttribute(RequestParameter.ATTR_ERROR, "Неверное имя пользователя или пароль");
            return PagePath.LOGIN;
        }
        HttpSession session = req.getSession();
        session.setAttribute(RequestParameter.SESSION_USER, optUser.get());
        logger.info("User logged in: {}", username);
        return "redirect:/controller?command=SHOW_ITEMS";
    }
}

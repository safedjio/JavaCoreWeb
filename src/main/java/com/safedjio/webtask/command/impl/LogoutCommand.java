package com.safedjio.webtask.command.impl;

import com.safedjio.webtask.command.Command;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogoutCommand implements Command {
    private static final Logger logger = LogManager.getLogger(LogoutCommand.class);

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession(false);
        if (session != null) {
            logger.info("User logged out: {}", session.getAttribute("user"));
            session.invalidate();
        }
        return "redirect:/controller?command=DEFAULT";
    }
}

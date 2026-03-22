package com.safedjio.javacoreweb.command.impl;

import com.safedjio.javacoreweb.command.Command;
import jakarta.servlet.http.HttpServletRequest;

public class DefaultCommand implements Command {
    @Override
    public String execute(HttpServletRequest request) {
        return "index.jsp";
    }
}

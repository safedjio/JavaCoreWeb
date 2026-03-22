package com.safedjio.webtask.command.impl;
import com.safedjio.webtask.command.Command;
import com.safedjio.webtask.util.PagePath;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DefaultCommand implements Command {
    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        return PagePath.INDEX;
    }
}

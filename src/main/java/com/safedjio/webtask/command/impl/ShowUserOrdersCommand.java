package com.safedjio.webtask.command.impl;

import com.safedjio.webtask.command.Command;
import com.safedjio.webtask.entity.User;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.service.CommonService;
import com.safedjio.webtask.service.impl.CommonServiceImpl;
import com.safedjio.webtask.util.PagePath;
import com.safedjio.webtask.util.RequestParameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ShowUserOrdersCommand implements Command {
    private final CommonService commonService = new CommonServiceImpl();

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServiceException {
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute(RequestParameter.SESSION_USER);
        req.setAttribute(RequestParameter.ATTR_ORDERS, commonService.findOrdersByUser(user.getId()));
        return PagePath.USER_ORDERS;
    }
}

package com.safedjio.webtask.command.impl;

import com.safedjio.webtask.command.Command;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.service.ItemService;
import com.safedjio.webtask.service.impl.ItemServiceImpl;
import com.safedjio.webtask.util.PagePath;
import com.safedjio.webtask.util.RequestParameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ShowItemsCommand implements Command {
    private final ItemService itemService = new ItemServiceImpl();

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServiceException {
        req.setAttribute(RequestParameter.ATTR_ITEMS, itemService.findAvailable());
        return PagePath.USER_ITEMS;
    }
}

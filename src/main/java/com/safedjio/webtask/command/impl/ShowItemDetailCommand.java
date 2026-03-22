package com.safedjio.webtask.command.impl;

import com.safedjio.webtask.command.Command;
import com.safedjio.webtask.entity.Item;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.service.ItemService;
import com.safedjio.webtask.service.impl.ItemServiceImpl;
import com.safedjio.webtask.util.PagePath;
import com.safedjio.webtask.util.RequestParameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Optional;

public class ShowItemDetailCommand implements Command {
    private final ItemService itemService = new ItemServiceImpl();

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServiceException {
        int id = Integer.parseInt(req.getParameter(RequestParameter.ITEM_ID));
        Optional<Item> item = itemService.findById(id);
        if (item.isEmpty()) {
            req.setAttribute(RequestParameter.ATTR_ERROR, "Товар не найден");
            return PagePath.ERROR;
        }
        req.setAttribute(RequestParameter.ATTR_ITEM, item.get());
        return PagePath.USER_ITEM_DETAIL;
    }
}

package com.safedjio.webtask.command.impl;

import com.safedjio.webtask.command.Command;
import com.safedjio.webtask.entity.User;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.service.CommonService;
import com.safedjio.webtask.service.impl.CommonServiceImpl;
import com.safedjio.webtask.util.RequestParameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CreateOrderCommand implements Command {
    private static final Logger logger = LogManager.getLogger(CreateOrderCommand.class);
    private final CommonService commonService = new CommonServiceImpl();

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServiceException {
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute(RequestParameter.SESSION_USER);
        int itemId   = Integer.parseInt(req.getParameter(RequestParameter.ITEM_ID));
        int quantity = Integer.parseInt(req.getParameter(RequestParameter.QUANTITY));
        try {
            commonService.createOrder(user.getId(), itemId, quantity);
            logger.info("Order created: userId={}, itemId={}", user.getId(), itemId);
            return "redirect:/controller?command=SHOW_USER_ORDERS&success=ordered";
        } catch (ServiceException e) {
            req.setAttribute(RequestParameter.ATTR_ERROR, e.getMessage());
            return "redirect:/controller?command=SHOW_ITEM_DETAIL&itemId=" + itemId + "&error=" + e.getMessage();
        }
    }
}

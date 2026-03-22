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

public class CancelOrderCommand implements Command {
    private static final Logger logger = LogManager.getLogger(CancelOrderCommand.class);
    private final CommonService commonService = new CommonServiceImpl();

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServiceException {
        HttpSession session = req.getSession(false);
        User user    = (User) session.getAttribute(RequestParameter.SESSION_USER);
        int orderId  = Integer.parseInt(req.getParameter(RequestParameter.ORDER_ID));
        try {
            commonService.cancelOrder(orderId, user.getId());
            logger.info("Order cancelled: orderId={}, userId={}", orderId, user.getId());
        } catch (ServiceException e) {
            logger.warn("Cancel order failed: {}", e.getMessage());
        }
        return "redirect:/controller?command=SHOW_USER_ORDERS";
    }
}

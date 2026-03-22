package com.safedjio.webtask.service;
import com.safedjio.webtask.entity.Order;
import com.safedjio.webtask.entity.OrderStatus;
import com.safedjio.webtask.exception.ServiceException;
import java.util.List;

public interface CommonService {
    List<Order> findAllOrders() throws ServiceException;
    List<Order> findOrdersByUser(int userId) throws ServiceException;
    boolean createOrder(int userId, int itemId, int quantity) throws ServiceException;
    boolean cancelOrder(int orderId, int userId) throws ServiceException;
    boolean updateOrderStatus(int orderId, OrderStatus status) throws ServiceException;
}

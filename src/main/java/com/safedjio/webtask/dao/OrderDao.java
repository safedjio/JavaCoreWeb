package com.safedjio.webtask.dao;
import com.safedjio.webtask.entity.Order;
import com.safedjio.webtask.entity.OrderStatus;
import com.safedjio.webtask.exception.DaoException;
import java.util.List;

public interface OrderDao extends BaseDao<Order> {
    List<Order> findByUserId(int userId) throws DaoException;
    boolean updateStatus(int orderId, OrderStatus status) throws DaoException;
}

package com.safedjio.webtask.service.impl;

import com.safedjio.webtask.dao.ItemDao;
import com.safedjio.webtask.dao.OrderDao;
import com.safedjio.webtask.dao.impl.ItemDaoImpl;
import com.safedjio.webtask.dao.impl.OrderDaoImpl;
import com.safedjio.webtask.entity.Item;
import com.safedjio.webtask.entity.Order;
import com.safedjio.webtask.entity.OrderStatus;
import com.safedjio.webtask.exception.DaoException;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.service.CommonService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Optional;

public class CommonServiceImpl implements CommonService {

    private static final Logger logger = LogManager.getLogger(CommonServiceImpl.class);
    private final OrderDao orderDao = new OrderDaoImpl();
    private final ItemDao  itemDao  = new ItemDaoImpl();

    @Override
    public List<Order> findAllOrders() throws ServiceException {
        try { return orderDao.findAll(); }
        catch (DaoException e) { throw new ServiceException("findAllOrders error", e); }
    }

    @Override
    public List<Order> findOrdersByUser(int userId) throws ServiceException {
        try { return orderDao.findByUserId(userId); }
        catch (DaoException e) { throw new ServiceException("findOrdersByUser error", e); }
    }

    @Override
    public boolean createOrder(int userId, int itemId, int quantity) throws ServiceException {
        if (quantity <= 0) throw new ServiceException("Количество должно быть больше нуля");
        try {
            Optional<Item> optItem = itemDao.findById(itemId);
            if (optItem.isEmpty()) throw new ServiceException("Товар не найден");
            Item item = optItem.get();
            if (item.getQuantity() < quantity) throw new ServiceException("Недостаточно товара на складе");
            item.setQuantity(item.getQuantity() - quantity);
            itemDao.update(item);
            Order order = new Order();
            order.setUserId(userId); order.setItemId(itemId);
            order.setQuantity(quantity); order.setStatus(OrderStatus.PENDING);
            return orderDao.save(order);
        } catch (DaoException e) { throw new ServiceException("createOrder error", e); }
    }

    @Override
    public boolean cancelOrder(int orderId, int userId) throws ServiceException {
        try {
            Optional<Order> optOrder = orderDao.findById(orderId);
            if (optOrder.isEmpty()) throw new ServiceException("Заказ не найден");
            Order order = optOrder.get();
            if (order.getUserId() != userId) throw new ServiceException("Нет прав для отмены заказа");
            if (order.getStatus() != OrderStatus.PENDING) throw new ServiceException("Можно отменить только PENDING заказ");
            Optional<Item> optItem = itemDao.findById(order.getItemId());
            optItem.ifPresent(item -> {
                item.setQuantity(item.getQuantity() + order.getQuantity());
                try { itemDao.update(item); } catch (DaoException e) { logger.warn("Failed to restore stock", e); }
            });
            return orderDao.updateStatus(orderId, OrderStatus.CANCELLED);
        } catch (DaoException e) { throw new ServiceException("cancelOrder error", e); }
    }

    @Override
    public boolean updateOrderStatus(int orderId, OrderStatus status) throws ServiceException {
        try { return orderDao.updateStatus(orderId, status); }
        catch (DaoException e) { throw new ServiceException("updateOrderStatus error", e); }
    }
}

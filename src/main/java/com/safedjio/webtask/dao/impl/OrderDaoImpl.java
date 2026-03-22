package com.safedjio.webtask.dao.impl;

import com.safedjio.webtask.dao.OrderDao;
import com.safedjio.webtask.entity.Item;
import com.safedjio.webtask.entity.Order;
import com.safedjio.webtask.entity.OrderStatus;
import com.safedjio.webtask.exception.DaoException;
import com.safedjio.webtask.pool.ConnectionPool;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderDaoImpl implements OrderDao {

    private static final String SQL_FIND_ALL =
        "SELECT o.id,o.user_id,o.item_id,o.quantity,o.status,o.created_at," +
        "i.title,i.author,i.price,i.genre FROM orders o JOIN items i ON o.item_id=i.id ORDER BY o.created_at DESC";
    private static final String SQL_FIND_BY_ID =
        "SELECT o.id,o.user_id,o.item_id,o.quantity,o.status,o.created_at," +
        "i.title,i.author,i.price,i.genre FROM orders o JOIN items i ON o.item_id=i.id WHERE o.id=?";
    private static final String SQL_FIND_BY_USER =
        "SELECT o.id,o.user_id,o.item_id,o.quantity,o.status,o.created_at," +
        "i.title,i.author,i.price,i.genre FROM orders o JOIN items i ON o.item_id=i.id WHERE o.user_id=? ORDER BY o.created_at DESC";
    private static final String SQL_SAVE =
        "INSERT INTO orders(user_id,item_id,quantity,status) VALUES(?,?,?,'PENDING')";
    private static final String SQL_UPDATE =
        "UPDATE orders SET quantity=?,status=? WHERE id=?";
    private static final String SQL_UPDATE_STATUS =
        "UPDATE orders SET status=? WHERE id=?";
    private static final String SQL_DELETE = "DELETE FROM orders WHERE id=?";

    @Override
    public List<Order> findAll() throws DaoException {
        List<Order> list = new ArrayList<>();
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { throw new DaoException("findAll orders", e); }
        return list;
    }

    @Override
    public Optional<Order> findById(int id) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_BY_ID)) {
            ps.setInt(1,id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) { throw new DaoException("findById order id=" + id, e); }
        return Optional.empty();
    }

    @Override
    public List<Order> findByUserId(int userId) throws DaoException {
        List<Order> list = new ArrayList<>();
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_BY_USER)) {
            ps.setInt(1,userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) { throw new DaoException("findByUserId=" + userId, e); }
        return list;
    }

    @Override
    public boolean save(Order o) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_SAVE)) {
            ps.setInt(1,o.getUserId()); ps.setInt(2,o.getItemId()); ps.setInt(3,o.getQuantity());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("save order", e); }
    }

    @Override
    public boolean update(Order o) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_UPDATE)) {
            ps.setInt(1,o.getQuantity()); ps.setString(2,o.getStatus().name()); ps.setInt(3,o.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("update order id=" + o.getId(), e); }
    }

    @Override
    public boolean updateStatus(int orderId, OrderStatus status) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_UPDATE_STATUS)) {
            ps.setString(1,status.name()); ps.setInt(2,orderId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("updateStatus order id=" + orderId, e); }
    }

    @Override
    public boolean delete(int id) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_DELETE)) {
            ps.setInt(1,id); return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("delete order id=" + id, e); }
    }

    private Order mapRow(ResultSet rs) throws SQLException {
        Order o = new Order();
        o.setId(rs.getInt("id")); o.setUserId(rs.getInt("user_id"));
        o.setItemId(rs.getInt("item_id")); o.setQuantity(rs.getInt("quantity"));
        o.setStatus(OrderStatus.valueOf(rs.getString("status")));
        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) o.setCreatedAt(ts.toLocalDateTime());
        Item item = new Item();
        item.setId(rs.getInt("item_id")); item.setTitle(rs.getString("title"));
        item.setAuthor(rs.getString("author")); item.setPrice(rs.getBigDecimal("price"));
        item.setGenre(rs.getString("genre"));
        o.setItem(item);
        return o;
    }
}

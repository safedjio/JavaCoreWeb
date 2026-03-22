package com.safedjio.webtask.dao.impl;

import com.safedjio.webtask.dao.ItemDao;
import com.safedjio.webtask.entity.Item;
import com.safedjio.webtask.exception.DaoException;
import com.safedjio.webtask.pool.ConnectionPool;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ItemDaoImpl implements ItemDao {

    private static final String SQL_FIND_ALL =
        "SELECT id,title,author,price,quantity,description,genre FROM items ORDER BY title";
    private static final String SQL_FIND_BY_ID =
        "SELECT id,title,author,price,quantity,description,genre FROM items WHERE id=?";
    private static final String SQL_FIND_BY_GENRE =
        "SELECT id,title,author,price,quantity,description,genre FROM items WHERE genre=?";
    private static final String SQL_FIND_AVAILABLE =
        "SELECT id,title,author,price,quantity,description,genre FROM items WHERE quantity>0 ORDER BY title";
    private static final String SQL_SAVE =
        "INSERT INTO items(title,author,price,quantity,description,genre) VALUES(?,?,?,?,?,?)";
    private static final String SQL_UPDATE =
        "UPDATE items SET title=?,author=?,price=?,quantity=?,description=?,genre=? WHERE id=?";
    private static final String SQL_DELETE = "DELETE FROM items WHERE id=?";

    @Override
    public List<Item> findAll() throws DaoException {
        List<Item> list = new ArrayList<>();
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { throw new DaoException("findAll items", e); }
        return list;
    }

    @Override
    public Optional<Item> findById(int id) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) { throw new DaoException("findById item id=" + id, e); }
        return Optional.empty();
    }

    @Override
    public List<Item> findByGenre(String genre) throws DaoException {
        List<Item> list = new ArrayList<>();
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_BY_GENRE)) {
            ps.setString(1, genre);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) { throw new DaoException("findByGenre=" + genre, e); }
        return list;
    }

    @Override
    public List<Item> findAvailable() throws DaoException {
        List<Item> list = new ArrayList<>();
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_AVAILABLE);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { throw new DaoException("findAvailable items", e); }
        return list;
    }

    @Override
    public boolean save(Item i) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_SAVE)) {
            ps.setString(1,i.getTitle()); ps.setString(2,i.getAuthor());
            ps.setBigDecimal(3,i.getPrice()); ps.setInt(4,i.getQuantity());
            ps.setString(5,i.getDescription()); ps.setString(6,i.getGenre());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("save item", e); }
    }

    @Override
    public boolean update(Item i) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_UPDATE)) {
            ps.setString(1,i.getTitle()); ps.setString(2,i.getAuthor());
            ps.setBigDecimal(3,i.getPrice()); ps.setInt(4,i.getQuantity());
            ps.setString(5,i.getDescription()); ps.setString(6,i.getGenre());
            ps.setInt(7,i.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("update item id=" + i.getId(), e); }
    }

    @Override
    public boolean delete(int id) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_DELETE)) {
            ps.setInt(1,id); return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("delete item id=" + id, e); }
    }

    private Item mapRow(ResultSet rs) throws SQLException {
        Item i = new Item();
        i.setId(rs.getInt("id")); i.setTitle(rs.getString("title"));
        i.setAuthor(rs.getString("author")); i.setPrice(rs.getBigDecimal("price"));
        i.setQuantity(rs.getInt("quantity")); i.setDescription(rs.getString("description"));
        i.setGenre(rs.getString("genre"));
        return i;
    }
}

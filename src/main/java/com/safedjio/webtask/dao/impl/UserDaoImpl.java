package com.safedjio.webtask.dao.impl;

import com.safedjio.webtask.dao.UserDao;
import com.safedjio.webtask.entity.User;
import com.safedjio.webtask.exception.DaoException;
import com.safedjio.webtask.pool.ConnectionPool;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDaoImpl implements UserDao {

    private static final String SQL_FIND_ALL =
        "SELECT id,username,email,password FROM users";
    private static final String SQL_FIND_BY_ID =
        "SELECT id,username,email,password FROM users WHERE id=?";
    private static final String SQL_FIND_BY_USERNAME =
        "SELECT id,username,email,password FROM users WHERE username=?";
    private static final String SQL_FIND_BY_EMAIL =
        "SELECT id,username,email,password FROM users WHERE email=?";
    private static final String SQL_FIND_BY_USERNAME_AND_PASSWORD =
        "SELECT id,username,email,password FROM users WHERE username=? AND password=SHA2(?,256)";
    private static final String SQL_SAVE =
        "INSERT INTO users(username,email,password) VALUES(?,?,SHA2(?,256))";
    private static final String SQL_UPDATE =
        "UPDATE users SET username=?,email=? WHERE id=?";
    private static final String SQL_DELETE =
        "DELETE FROM users WHERE id=?";

    @Override
    public List<User> findAll() throws DaoException {
        List<User> list = new ArrayList<>();
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { throw new DaoException("findAll users", e); }
        return list;
    }

    @Override
    public Optional<User> findById(int id) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) { throw new DaoException("findById user id=" + id, e); }
        return Optional.empty();
    }

    @Override
    public Optional<User> findByUsername(String username) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_BY_USERNAME)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) { throw new DaoException("findByUsername=" + username, e); }
        return Optional.empty();
    }

    @Override
    public Optional<User> findByEmail(String email) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_BY_EMAIL)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) { throw new DaoException("findByEmail=" + email, e); }
        return Optional.empty();
    }

    @Override
    public Optional<User> findByUsernameAndPassword(String username, String password) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_FIND_BY_USERNAME_AND_PASSWORD)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) { throw new DaoException("findByUsernameAndPassword", e); }
        return Optional.empty();
    }

    @Override
    public boolean save(User u) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_SAVE)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPassword());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("save user", e); }
    }

    @Override
    public boolean update(User u) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_UPDATE)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getEmail());
            ps.setInt(3, u.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("update user id=" + u.getId(), e); }
    }

    @Override
    public boolean delete(int id) throws DaoException {
        try (Connection c = ConnectionPool.getInstance().getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_DELETE)) {
            ps.setInt(1, id); return ps.executeUpdate() > 0;
        } catch (SQLException e) { throw new DaoException("delete user id=" + id, e); }
    }

    private User mapRow(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id")); u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email")); u.setPassword(rs.getString("password"));
        return u;
    }
}

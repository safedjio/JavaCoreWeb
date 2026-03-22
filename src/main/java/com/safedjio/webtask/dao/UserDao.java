package com.safedjio.webtask.dao;
import com.safedjio.webtask.entity.User;
import com.safedjio.webtask.exception.DaoException;
import java.util.Optional;

public interface UserDao extends BaseDao<User> {
    Optional<User> findByUsername(String username) throws DaoException;
    Optional<User> findByEmail(String email) throws DaoException;
    Optional<User> findByUsernameAndPassword(String username, String password) throws DaoException;
}

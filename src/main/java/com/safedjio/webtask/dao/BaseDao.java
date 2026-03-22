package com.safedjio.webtask.dao;
import com.safedjio.webtask.exception.DaoException;
import java.util.List;
import java.util.Optional;

public interface BaseDao<T> {
    List<T> findAll() throws DaoException;
    Optional<T> findById(int id) throws DaoException;
    boolean save(T entity) throws DaoException;
    boolean update(T entity) throws DaoException;
    boolean delete(int id) throws DaoException;
}

package com.safedjio.webtask.dao;
import com.safedjio.webtask.entity.Item;
import com.safedjio.webtask.exception.DaoException;
import java.util.List;

public interface ItemDao extends BaseDao<Item> {
    List<Item> findByGenre(String genre) throws DaoException;
    List<Item> findAvailable() throws DaoException;
}

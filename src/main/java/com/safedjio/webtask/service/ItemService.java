package com.safedjio.webtask.service;
import com.safedjio.webtask.entity.Item;
import com.safedjio.webtask.exception.ServiceException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ItemService {
    List<Item> findAll() throws ServiceException;
    List<Item> findAvailable() throws ServiceException;
    Optional<Item> findById(int id) throws ServiceException;
    boolean create(String title, String author, BigDecimal price,
                   int quantity, String description, String genre) throws ServiceException;
    boolean update(Item item) throws ServiceException;
    boolean delete(int id) throws ServiceException;
}

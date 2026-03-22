package com.safedjio.webtask.service.impl;

import com.safedjio.webtask.dao.ItemDao;
import com.safedjio.webtask.dao.impl.ItemDaoImpl;
import com.safedjio.webtask.entity.Item;
import com.safedjio.webtask.exception.DaoException;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.service.ItemService;
import com.safedjio.webtask.validator.ItemValidator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ItemServiceImpl implements ItemService {

    private static final Logger logger = LogManager.getLogger(ItemServiceImpl.class);
    private final ItemDao itemDao = new ItemDaoImpl();

    @Override
    public List<Item> findAll() throws ServiceException {
        try { return itemDao.findAll(); }
        catch (DaoException e) { throw new ServiceException("findAll items error", e); }
    }

    @Override
    public List<Item> findAvailable() throws ServiceException {
        try { return itemDao.findAvailable(); }
        catch (DaoException e) { throw new ServiceException("findAvailable error", e); }
    }

    @Override
    public Optional<Item> findById(int id) throws ServiceException {
        try { return itemDao.findById(id); }
        catch (DaoException e) { throw new ServiceException("findById item error", e); }
    }

    @Override
    public boolean create(String title, String author, BigDecimal price,
                          int quantity, String description, String genre) throws ServiceException {
        if (!ItemValidator.isValid(title, author, price, quantity))
            throw new ServiceException("Некорректные данные товара");
        try {
            Item item = new Item();
            item.setTitle(title); item.setAuthor(author); item.setPrice(price);
            item.setQuantity(quantity); item.setDescription(description); item.setGenre(genre);
            return itemDao.save(item);
        } catch (DaoException e) { throw new ServiceException("create item error", e); }
    }

    @Override
    public boolean update(Item item) throws ServiceException {
        if (!ItemValidator.isValid(item.getTitle(), item.getAuthor(), item.getPrice(), item.getQuantity()))
            throw new ServiceException("Некорректные данные товара");
        try { return itemDao.update(item); }
        catch (DaoException e) { throw new ServiceException("update item error", e); }
    }

    @Override
    public boolean delete(int id) throws ServiceException {
        try { return itemDao.delete(id); }
        catch (DaoException e) { throw new ServiceException("delete item error", e); }
    }
}

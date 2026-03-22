package com.safedjio.webtask.service.impl;

import com.safedjio.webtask.dao.UserDao;
import com.safedjio.webtask.dao.impl.UserDaoImpl;
import com.safedjio.webtask.entity.User;
import com.safedjio.webtask.exception.DaoException;
import com.safedjio.webtask.exception.ServiceException;
import com.safedjio.webtask.service.UserService;
import com.safedjio.webtask.validator.UserValidator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Optional;

public class UserServiceImpl implements UserService {

    private static final Logger logger = LogManager.getLogger(UserServiceImpl.class);
    private final UserDao userDao = new UserDaoImpl();

    @Override
    public Optional<User> login(String username, String password) throws ServiceException {
        if (!UserValidator.isValidUsername(username) || !UserValidator.isValidPassword(password)) {
            logger.warn("Invalid login data for username={}", username);
            return Optional.empty();
        }
        try { return userDao.findByUsernameAndPassword(username, password); }
        catch (DaoException e) { throw new ServiceException("Login error", e); }
    }

    @Override
    public boolean register(String username, String email, String password) throws ServiceException {
        if (!UserValidator.isValidUsername(username) || !UserValidator.isValidEmail(email)
                || !UserValidator.isValidPassword(password)) {
            throw new ServiceException("Некорректные данные при регистрации");
        }
        try {
            if (userDao.findByUsername(username).isPresent())
                throw new ServiceException("Пользователь с таким именем уже существует");
            if (userDao.findByEmail(email).isPresent())
                throw new ServiceException("Пользователь с таким email уже существует");
            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            user.setPassword(password);
            return userDao.save(user);
        } catch (DaoException e) { throw new ServiceException("Register error", e); }
    }

    @Override
    public List<User> findAll() throws ServiceException {
        try { return userDao.findAll(); }
        catch (DaoException e) { throw new ServiceException("findAll users error", e); }
    }

    @Override
    public Optional<User> findById(int id) throws ServiceException {
        try { return userDao.findById(id); }
        catch (DaoException e) { throw new ServiceException("findById user error", e); }
    }

    @Override
    public boolean delete(int id) throws ServiceException {
        try { return userDao.delete(id); }
        catch (DaoException e) { throw new ServiceException("delete user error", e); }
    }
}

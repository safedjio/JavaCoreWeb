package com.safedjio.webtask.service;
import com.safedjio.webtask.entity.User;
import com.safedjio.webtask.exception.ServiceException;
import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<User> login(String username, String password) throws ServiceException;
    boolean register(String username, String email, String password) throws ServiceException;
    List<User> findAll() throws ServiceException;
    Optional<User> findById(int id) throws ServiceException;
    boolean delete(int id) throws ServiceException;
}

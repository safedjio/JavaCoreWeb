package com.safedjio.javacoreweb.dao;

public interface UserDao {
    boolean authenticate(String login, String password);
}

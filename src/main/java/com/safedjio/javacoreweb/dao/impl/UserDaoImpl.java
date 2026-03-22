package com.safedjio.javacoreweb.dao.impl;

import com.safedjio.javacoreweb.dao.BaseDao;
import com.safedjio.javacoreweb.dao.UserDao;
import com.safedjio.javacoreweb.entity.User;
import org.intellij.lang.annotations.Language;

import java.sql.*;
import java.util.List;
import java.util.Properties;

public class UserDaoImpl extends BaseDao<User> implements UserDao {
    public static final String SELECT_PASSWORD = "select password from users where lastname = ?";
    private static UserDaoImpl instance =  new UserDaoImpl();
    private UserDaoImpl() {
    }

    @Override
    public boolean insert(User user) {
        return false;
    }

    @Override
    public User update(User user) {
        return null;
    }

    @Override
    public boolean delete(User user) {
        return false;
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public boolean authenticate(String login, String password) {
        try{
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
        }catch(SQLException e){
            e.printStackTrace();
        }
        String url = "jdbc:mysql://localhost:3306/test";
        Properties prop = new Properties();
        prop.put("user","root");
        prop.put("password","12345678");
        prop.put("useUnicode","true");
        prop.put("characterEncoding","utf-8");
        prop.put("autoReconnect","true");
        prop.put("serverTimezone","UTC");
        prop.put("useSSL","true");
        prop.put("useLegacyDatetimeCode","false");
        prop.put("useJDBCCompliantTimezoneShift","true");
        prop.put("serverSslCert", "classpath:server.crt");

        boolean match = false;
        try(Connection connection = DriverManager.getConnection(url,prop);
            PreparedStatement statement = connection.prepareStatement(SELECT_PASSWORD)){
            statement.setString(1, login);
                ResultSet resultSet = statement.executeQuery();
                String passFromDb;
                if(resultSet.next()){
                    passFromDb = resultSet.getString(1);
                    match = password.equals(passFromDb);
                }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return match;
    }

    public static UserDaoImpl getInstance() {
        return instance;
    }
}

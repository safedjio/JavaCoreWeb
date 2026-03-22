package com.safedjio.webtask.pool;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ConnectionPool {

    private static final Logger logger = LogManager.getLogger(ConnectionPool.class);
    private static final AtomicBoolean instanceCreated = new AtomicBoolean(false);
    private static ConnectionPool instance;

    private final BlockingQueue<Connection> freeConnections;
    private final BlockingQueue<Connection> usedConnections;

    private ConnectionPool() {
        Properties props = loadProperties();
        String driver = props.getProperty("db.driver");
        String url    = props.getProperty("db.url");
        String user   = props.getProperty("db.username");
        String pass   = props.getProperty("db.password");
        int    size   = Integer.parseInt(props.getProperty("db.pool.size", "10"));
        try { Class.forName(driver); }
        catch (ClassNotFoundException e) { throw new RuntimeException("Driver not found", e); }

        freeConnections = new ArrayBlockingQueue<>(size);
        usedConnections = new ArrayBlockingQueue<>(size);
        for (int i = 0; i < size; i++) {
            try {
                Connection real = DriverManager.getConnection(url, user, pass);
                freeConnections.add(createProxy(real));
            } catch (SQLException e) { logger.error("Error creating connection #{}", i, e); }
        }
        logger.info("Connection pool initialized. Size: {}", freeConnections.size());
    }

    private Connection createProxy(Connection real) {
        return (Connection) Proxy.newProxyInstance(
            real.getClass().getClassLoader(),
            new Class[]{Connection.class},
            (proxy, method, args) -> {
                if ("close".equals(method.getName())) {
                    usedConnections.remove(proxy);
                    freeConnections.offer((Connection) proxy);
                    return null;
                }
                return method.invoke(real, args);
            });
    }

    public static ConnectionPool getInstance() {
        if (!instanceCreated.get()) {
            if (instanceCreated.compareAndSet(false, true)) {
                instance = new ConnectionPool();
            }
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            Connection connection = freeConnections.take();
            usedConnections.offer(connection);
            return connection;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while getting connection", e);
        }
    }

    private Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("db.properties")) {
            if (is == null) throw new RuntimeException("db.properties not found");
            props.load(is);
        } catch (IOException e) { throw new RuntimeException("Cannot load db.properties", e); }
        return props;
    }
}

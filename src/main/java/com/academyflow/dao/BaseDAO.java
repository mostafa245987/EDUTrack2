package com.academyflow.dao;

import com.academyflow.database.DatabaseManager;
import java.sql.Connection;

/**
 * Base DAO class to provide database connection
 * @param <T>
 */
public abstract class BaseDAO<T> implements GenericDAO<T> {
    protected Connection connection;

    public BaseDAO() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }
}

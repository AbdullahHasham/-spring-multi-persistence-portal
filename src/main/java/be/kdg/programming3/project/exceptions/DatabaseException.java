package be.kdg.programming3.project.exceptions;

import org.springframework.dao.DataAccessException;

import java.sql.SQLException;

public class DatabaseException extends RuntimeException {


    public DatabaseException(String message, DataAccessException cause) {
        super(message, cause);
    }

    public DatabaseException(String message) {
        super(message);
    }
}


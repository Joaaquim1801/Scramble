package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DataBase {

    private Connection connection;
    private static DataBase INSTANCE = null;

    private DataBase() {
        try{
            this.connection = DriverManager.getConnection("jdbc:sqlite:src/config/passwords.db");
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);  // set timeout to 30 sec.
            String sql = "CREATE TABLE IF NOT EXISTS passwords (id INTEGER PRIMARY KEY AUTOINCREMENT, password TEXT NOT NULL, created_at TEXT NOT NULL)";
            statement.executeUpdate(sql);
        }
        catch (SQLException e){
            System.err.println("There was an error creating the file");
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public static DataBase getINSTANCE() {
        if(INSTANCE == null){
            INSTANCE = new DataBase();
        }
        return INSTANCE;
    }

    public void closeConnection(){
        try {
            this.connection.close();
        } catch (SQLException e) {
            System.err.println("There was an error closing the connection to the database");
            throw new RuntimeException(e);
        }
    }

    }


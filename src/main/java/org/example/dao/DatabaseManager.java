package org.example.dao;

import java.sql.Connection;
import java.sql.DriverManager;

//Sous forme de Singleton avec constructeur privé et instance unique
public class DatabaseManager {

    private static final String JDBC_URL = "jdbc:h2:./data/testdb;AUTO_SERVER=TRUE";
    private static final String JDBC_USER = "sa";
    private static final String JDBC_PASSWORD = "";

    private static DatabaseManager instance;
    private Connection connection;

    private DatabaseManager() throws Exception {
        // Charger le driver, sur certaine version il faut le mettre
        //Class.forName("org.h2.Driver");

        // Établir la connexion
        this.connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
        System.out.println("Connexion à la base H2 établie.");
    }

    public static DatabaseManager getInstance() throws Exception {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Connexion fermée.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

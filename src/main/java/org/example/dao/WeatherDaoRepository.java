package org.example.dao;

import org.example.model.WeatherBean;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;

public class WeatherDaoRepository {

    private Connection connection;
    public WeatherDaoRepository() throws Exception {
        this.connection = DatabaseManager.getInstance().getConnection();
    }


    public static void main(String[] args) throws Exception {

        try {
            WeatherDaoRepository repository = new WeatherDaoRepository();
            repository.createTable();
            //repository.insertData(WeatherRepository.loadWeather("Toulouse"));
            var students = repository.getWeatherByCityName("Toulouse");
            students.forEach(s->System.out.println(s));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createTable() throws Exception {
        String sql = """
                CREATE TABLE IF NOT EXISTS weather(
                    id INT AUTO_INCREMENT PRIMARY KEY, 
                    date BigInt, 
                    city VARCHAR(255), 
                    temp Double,
                    wind Double
                    )""";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table 'weather' créée avec succès!");
        }
    }

    public void insertData(WeatherBean weather) throws Exception {
        String sql = """
                INSERT INTO weather (date, city,  temp, wind)
                VALUES (?, ?, ?, ?)""";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, new Date().getTime());
            pstmt.setString(2, weather.getName());
            pstmt.setDouble(3, weather.getMain().getTemp());
            pstmt.setDouble(4, weather.getWind().getSpeed());
            pstmt.executeUpdate();
            System.out.println("Wheater " + weather.getName() + " ajouté!");
        }
    }

    public ArrayList<WeatherDao> getWeatherByCityName(String cityName ) throws SQLException {
        String sql = "SELECT * FROM weather where city = ? ";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, cityName);

            try(ResultSet rs = stmt.executeQuery()) {
                ArrayList<WeatherDao> weathers = new ArrayList<>();
                while (rs.next()) {
                    weathers.add(new WeatherDao(
                            rs.getLong("id"),
                            rs.getLong("date"),
                            rs.getString("city"),
                            rs.getDouble("temp"),
                            rs.getDouble("wind")
                            )
                    );
                }
                return weathers;
            }
        }
    }
}

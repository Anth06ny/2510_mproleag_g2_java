package org.example.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeatherDao {

    private long id;
    private long date;
    private String city;
    private double temp;
    private double wind;

}

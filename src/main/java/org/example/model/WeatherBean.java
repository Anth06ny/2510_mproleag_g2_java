package org.example.model;

import lombok.Data;

@Data
public class WeatherBean {
    private String name;
    private WindBean wind;
    private TempBean main;
}

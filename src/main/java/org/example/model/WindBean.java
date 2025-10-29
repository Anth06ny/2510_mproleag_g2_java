package org.example.model;

import lombok.Data;

@Data
public class WindBean {
    private double speed;

    public void add1Speed(){
        speed++;
    }
}

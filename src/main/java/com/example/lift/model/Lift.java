package com.example.lift.model;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class Lift {
    String direction = "Not Moving";
    boolean moving = false;
    public int floor  = 0;
    public int targetedFloor = 0;

    public Lift() {
    }
}


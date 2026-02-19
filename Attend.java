package com.codegnan.web.model;

public class Attend {

    private int id;
    private String name;
    private int attendance;

    public Attend(int id, String name, int attendance) {
        this.id = id;
        this.name = name;
        this.attendance = attendance;
    }

    // Getters & Setters

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAttendance() {
        return attendance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    @Override
    public String toString() {
        return id + "\t" + name + "\t" + attendance;
    }
}

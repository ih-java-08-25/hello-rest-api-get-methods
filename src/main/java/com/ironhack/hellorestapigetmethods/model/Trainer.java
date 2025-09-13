package com.ironhack.hellorestapigetmethods.model;

public class Trainer {
    private int id;
    private String name;
    private String region;
    private int badges;

    public Trainer() {
    }

    public Trainer(int id, String name, String region, int badges) {
        this.id = id;
        this.name = name;
        this.region = region;
        this.badges = badges;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getBadges() {
        return badges;
    }

    public void setBadges(int badges) {
        this.badges = badges;
    }
}

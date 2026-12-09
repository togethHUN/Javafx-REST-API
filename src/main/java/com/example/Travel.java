/*
* File: Travel.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft II/N
* Date: 2026-12-09
* Github: https://github.com/togethHUN/
* Licenc: MIT
*/

package com.example;

public class Travel {
    private int id;
    private String country;
    private String city;
    private String attraction;
    public Travel() {}
    public Travel(String country, String city, String attraction) {
        this.country = country;
        this.city = city;
        this.attraction = attraction;
    }
    public Travel(int id, String country, String city, String attraction) {
        this.id = id;
        this.country = country;
        this.city = city;
        this.attraction = attraction;
    }

    
    @Override
    public String toString() {
        return "\n" + id + ":" + country + ":" + city + ":" + attraction;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getAttraction() {
        return attraction;
    }
    public void setAttraction(String attraction) {
        this.attraction = attraction;
    }
}

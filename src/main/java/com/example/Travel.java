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
        return "\nid: " + id + ", country: " + country + ", city: " + city + ", attraction: " + attraction;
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

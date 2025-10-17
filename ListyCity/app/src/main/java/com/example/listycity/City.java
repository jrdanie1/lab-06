package com.example.listycity;

import java.util.Objects;

/*** This is a class that defines a City.*/
public class City implements Comparable<City> {
    private String city;
    private String province;
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }
    String getCityName() {
        return this.city;
    }
    String getProvinceName() {
        return this.province;
    }
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City cityObj = (City) obj;
        return city.equals(cityObj.city) && province.equals(cityObj.province);
    }
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }

}


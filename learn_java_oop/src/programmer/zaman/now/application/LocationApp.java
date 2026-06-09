package programmer.zaman.now.application;

import programmer.zaman.now.data.City;

public class LocationApp {
    public static void main(String[] args) {
        var city = new City();
        city.name = "jakarta";
        System.out.println(city.name);
    }
}

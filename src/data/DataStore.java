package data;

import model.Hotel;

import java.util.*;

public class DataStore {

    public static List<Hotel> getHotels() {

        List<Hotel> hotels =
                new ArrayList<>();

        hotels.add(
                new Hotel("Sea View", 3000)
        );

        hotels.add(
                new Hotel("Budget Inn", 1500)
        );

        hotels.add(
                new Hotel("Luxury Stay", 5000)
        );

        return hotels;
    }
}
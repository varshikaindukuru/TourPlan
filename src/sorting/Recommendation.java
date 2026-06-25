package sorting;

import model.Hotel;

import java.util.*;

public class Recommendation {

    public static void sortHotels(List<Hotel> hotels) {

        hotels.sort(
                Comparator.comparingInt(h -> h.price)
        );
    }
}
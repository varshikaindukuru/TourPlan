package analytics;

import model.Hotel;

import java.util.*;

public class RangeQuery {

    public static void filterHotels(
            List<Hotel> hotels,
            int min,
            int max
    ) {

        for (Hotel h : hotels) {

            if (h.price >= min && h.price <= max) {

                System.out.println(
                        h.name + " : " + h.price
                );
            }
        }
    }
}
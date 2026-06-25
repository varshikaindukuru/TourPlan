package greedy;

import model.Activity;

import java.util.*;

public class ItineraryPlanner {

    public static List<String> plan(
            List<Activity> activities
    ) {

        activities.sort(
                Comparator.comparingInt(a -> a.end)
        );

        List<String> result = new ArrayList<>();

        int lastEnd = 0;

        for (Activity a : activities) {

            if (a.start >= lastEnd) {

                result.add(a.name);

                lastEnd = a.end;
            }
        }

        return result;
    }
}
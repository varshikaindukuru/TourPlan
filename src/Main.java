import java.util.Scanner;
import data.DBConnection;

import model.Booking;
import model.Tourist;
import model.Trip;

import service.TouristService;
import service.HotelService;
import service.RouteService;
import service.PackageService;
import service.ItineraryService;
import service.MoodService;
import service.WeatherService;
import service.PackingService;
import service.EmergencyService;

public class Main {

    public static void main(String[] args) {
    	
    	DBConnection.getConnection();

        Scanner sc = new Scanner(System.in);

        Tourist tourist = null;
        Booking booking = null;
        Trip trip = new Trip();

        while (true) {

            System.out.println("\n====================================");
            System.out.println("        TOURPLAN AI");
            System.out.println("====================================");
            System.out.println("1. Register Tourist");
            System.out.println("2. Select Trip Mood");
            System.out.println("3. Add Destinations & Attractions");
            System.out.println("4. Weather Recommendations");
            System.out.println("5. Find Shortest Route");
            System.out.println("6. Hotel Booking");
            System.out.println("7. View Travel Packages");
            System.out.println("8. Budget Optimization");
            System.out.println("9. Packing Assistant");
            System.out.println("10. Emergency Services");
            System.out.println("11. Generate Final Itinerary");
            System.out.println("12. Exit");

            System.out.print("\nEnter Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:

                tourist = TouristService.register(sc);
                break;

            case 2:

                System.out.println("\nSelect Trip Mood");
                System.out.println("1. Adventure");
                System.out.println("2. Relaxation");
                System.out.println("3. Spiritual");
                System.out.println("4. Family");
                System.out.println("5. Solo");

                int mood = sc.nextInt();
                sc.nextLine();

                if (mood == 1)
                    trip.mood = "Adventure";
                else if (mood == 2)
                    trip.mood = "Relaxation";
                else if (mood == 3)
                    trip.mood = "Spiritual";
                else if (mood == 4)
                    trip.mood = "Family";
                else
                    trip.mood = "Solo";

                MoodService.suggest(mood);
                break;

            case 3:

                System.out.print(
                        "\nHow many destinations? ");

                int n = sc.nextInt();
                sc.nextLine();

                for (int i = 0; i < n; i++) {

                    System.out.print(
                            "\nEnter Destination "
                                    + (i + 1)
                                    + " : ");

                    String d =
                            sc.nextLine();

                    trip.destinations.add(d);

                    System.out.print(
                            "How many attractions in "
                                    + d + " ? ");

                    int p = sc.nextInt();
                    sc.nextLine();

                    for (int j = 0; j < p; j++) {

                        System.out.print(
                                "Enter Attraction "
                                        + (j + 1)
                                        + " : ");

                        String a =
                                sc.nextLine();

                        trip.attractions.add(a);
                    }
                }

                break;

            case 4:

                System.out.print(
                        "\nEnter Month : ");

                String month =
                        sc.nextLine();

                WeatherService.recommend(month);
                break;

            case 5:

                System.out.print(
                        "\nEnter Source : ");

                String src =
                        sc.nextLine();

                System.out.print(
                        "Enter Destination : ");

                String dest =
                        sc.nextLine();

                RouteService.showRoute(src, dest);

                break;

            case 6:

                booking =
                        HotelService.bookHotel(sc);

                System.out.println(
                        "\nBooking Successful");

                booking.display();

                break;

            case 7:

                PackageService.showPackages();

                break;

            case 8:

                System.out.print(
                        "\nEnter Budget : ");

                trip.budget =
                        sc.nextInt();

                sc.nextLine();

                System.out.println(
                        "\nBudget Saved Successfully!");

                break;

            case 9:

                System.out.print(
                        "\nEnter Destination : ");

                String place =
                        sc.nextLine();

                System.out.print(
                        "Enter Month : ");

                String mon =
                        sc.nextLine();

                PackingService.suggest(
                        place,
                        mon);

                break;

            case 10:

                EmergencyService.show();

                break;

            case 11:

                System.out.println(
                        "\n================================");
                System.out.println(
                        "      FINAL ITINERARY");
                System.out.println(
                        "================================");

                if (tourist != null) {
                    System.out.println(
                            "\nTourist Details");
                    tourist.display();
                }

                System.out.println(
                        "\nTrip Mood : "
                                + trip.mood);

                System.out.println(
                        "\nDestinations");

                for (String s :
                        trip.destinations) {

                    System.out.println(
                            "• " + s);
                }

                System.out.println(
                        "\nAttractions");

                for (String s :
                        trip.attractions) {

                    System.out.println(
                            "• " + s);
                }

                if (booking != null) {

                    System.out.println(
                            "\nHotel Details");

                    booking.display();
                }

                System.out.println(
                        "\nBudget : Rs."
                                + trip.budget);

                System.out.println(
                        "\nTrip Score : ★★★★★");

                System.out.println(
                        "\nEnjoy Your Journey!");

                ItineraryService.generate();

                break;

            case 12:

                System.out.println(
                        "\nThank You For Using TourPlan AI");
                System.out.println(
                        "Visit Again!");

                sc.close();
                System.exit(0);

            default:

                System.out.println(
                        "\nInvalid Choice!");
            }
        }
    }
}
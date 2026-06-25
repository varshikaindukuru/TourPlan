package service;

public class PackingService {

    public static void suggest(
            String place,
            String month) {

        System.out.println(
                "\nPacking List");

        if(place.equalsIgnoreCase("Ooty")) {

            System.out.println(
                    "✓ Jacket");
            System.out.println(
                    "✓ Sweater");
            System.out.println(
                    "✓ Medicines");
        }
        else {

            System.out.println(
                    "✓ Sunglasses");
            System.out.println(
                    "✓ Water Bottle");
            System.out.println(
                    "✓ Sunscreen");
        }
    }
}
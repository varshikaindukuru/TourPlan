package service;

public class WeatherService {

    public static void recommend(
            String month) {

        System.out.println(
                "\nRecommended Places:");

        if(month.equalsIgnoreCase("June")
                || month.equalsIgnoreCase("July")) {

            System.out.println(
                    "• Ooty");
            System.out.println(
                    "• Munnar");
            System.out.println(
                    "• Coorg");
        }
        else {

            System.out.println(
                    "• Goa");
            System.out.println(
                    "• Hyderabad");
            System.out.println(
                    "• Pondicherry");
        }
    }
}
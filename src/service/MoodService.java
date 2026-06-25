package service;

public class MoodService {

    public static void suggest(int choice) {

        System.out.println();

        switch(choice) {

        case 1:
            System.out.println(
                    "Adventure Trip");
            System.out.println(
                    "Suggested Places:");
            System.out.println(
                    "• Manali");
            System.out.println(
                    "• Ladakh");
            System.out.println(
                    "• Rishikesh");
            break;

        case 2:
            System.out.println(
                    "Relaxation Trip");
            System.out.println(
                    "• Goa");
            System.out.println(
                    "• Kerala");
            System.out.println(
                    "• Pondicherry");
            break;

        case 3:
            System.out.println(
                    "Spiritual Trip");
            System.out.println(
                    "• Tirupati");
            System.out.println(
                    "• Varanasi");
            System.out.println(
                    "• Kedarnath");
            break;

        case 4:
            System.out.println(
                    "Family Trip");
            System.out.println(
                    "• Mysore");
            System.out.println(
                    "• Ooty");
            System.out.println(
                    "• Jaipur");
            break;

        case 5:
            System.out.println(
                    "Solo Trip");
            System.out.println(
                    "• Goa");
            System.out.println(
                    "• Hampi");
            System.out.println(
                    "• Coorg");
        }
    }
}
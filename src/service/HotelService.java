package service;

import java.util.Scanner;
import model.Booking;

public class HotelService {

    public static Booking bookHotel(
            Scanner sc) {

        System.out.println(
                "\n1. Sea View Resort");
        System.out.println(
                "2. Grand Palace Hotel");
        System.out.println(
                "3. Green Valley Inn");

        System.out.print(
                "\nSelect Hotel : ");

        int choice =
                sc.nextInt();

        System.out.print(
                "Days : ");

        int days =
                sc.nextInt();

        String hotel = "";

        if (choice == 1)
            hotel = "Sea View Resort";
        else if (choice == 2)
            hotel = "Grand Palace Hotel";
        else
            hotel = "Green Valley Inn";

        int amount = days * 3000;

        return new Booking(
                5001,
                hotel,
                days,
                amount);
    }
}
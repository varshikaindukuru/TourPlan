package model;

public class Booking {

    private int bookingId;
    private String hotelName;
    private int days;
    private int amount;

    public Booking(int bookingId,
                   String hotelName,
                   int days,
                   int amount) {
        this.bookingId = bookingId;
        this.hotelName = hotelName;
        this.days = days;
        this.amount = amount;
    }

    public void display() {
        System.out.println("Booking ID : " + bookingId);
        System.out.println("Hotel : " + hotelName);
        System.out.println("Days : " + days);
        System.out.println("Amount : Rs." + amount);
    }
}
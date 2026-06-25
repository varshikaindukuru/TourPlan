package model;

public class Tourist {

    private int id;
    private String name;
    private String phone;
    private String email;

    public Tourist(int id, String name,
                   String phone,
                   String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void display() {
        System.out.println("Tourist ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Phone : " + phone);
        System.out.println("Email : " + email);
    }
}
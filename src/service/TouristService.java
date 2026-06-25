package service;

import java.util.Scanner;
import model.Tourist;

public class TouristService {

	public static Tourist register(Scanner sc) {

	    System.out.print("Enter Tourist ID : ");
	    int id = sc.nextInt();
	    sc.nextLine();

	    System.out.print("Enter Name : ");
	    String name = sc.nextLine();

	    System.out.print("Enter Phone : ");
	    String phone = sc.nextLine();

	    System.out.print("Enter Email : ");
	    String email = sc.nextLine();

	    Tourist t = new Tourist(
	            id,
	            name,
	            phone,
	            email);

	    System.out.println("\nRegistration Successful");

	    return t;
	}
}
  
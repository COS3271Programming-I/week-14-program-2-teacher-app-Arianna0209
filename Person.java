package week14;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Person {
	static Scanner userinput = new Scanner(System.in);
	
	protected String firstName;
	protected String lastName;
	protected String gender;
	protected int age;
	protected double weight;
	protected String height;
	protected String ethnicGroup;
	protected String religion;
	protected String profession;
	
	public Person () {
		profession = "";
		System.out.println("Enter the following information about your person: ");
		System.out.print("First Name: ");
		firstName = userinput.nextLine();
		System.out.print("Last Name: ");
		lastName = userinput.nextLine();
		System.out.print("Gender: ");
		gender = userinput.nextLine();
		age = intTry("Age: ");
		weight = doubleTry("Weight (lbs): ");
		System.out.print("Height (ex 5ft 5in): ");
		height = userinput.nextLine();
		System.out.print("Ethnic Group: ");
		ethnicGroup = userinput.nextLine();
		System.out.print("Religion: ");
		religion = userinput.nextLine();
	}
	
	public void print() {
		System.out.format("\nInformation about %s %s:\n", firstName, lastName);
		System.out.println("Gender: " + gender);
		System.out.println("Age: " + age);
		System.out.println("Weight: " + weight);
		System.out.println("Height: " + height);
		System.out.println("Ethnic Group: " + ethnicGroup);
		System.out.println("Religion: " + religion);
	}

	public void greeting() {
		System.out.println("\nHello there! How are you?");
	}

	public void prayer() {
		System.out.println("\nOur Father, which art in heaven," + "\nHallowed be thy Name." + "\nThy kingdom come."
				+ "\nThy will be done, in earth as it is in heaven." + "\nGive us this day our daily bread."
				+ "\nAnd forgive us our trespasses," + "\nAs we forgive them that trespass against us."
				+ "\nAnd lead us not into temptation," + "\nBut deliver us from evil."
				+ "\nFor thine is the kingdom, The power, and the glory," + "\nFor ever and ever." + "\nAmen.");
	}

	public void nap() throws InterruptedException {
		System.out.println("\nI think it's time for me to take a rest...");
		Thread.sleep(400);
		System.out.print("Z");
		for (int count = 0; count <= 3; count++) {
			Thread.sleep(400);
			System.out.print("z");
		}
		System.out.println();
	}

	public void eat() throws InterruptedException {
		System.out.println("\nI'm hungry, what should I eat? ");
		String foodToEat = userinput.nextLine();
		Thread.sleep(500);
		System.out.println("Yum! That " + foodToEat + " was good!");
	}

	public String getFullName() {
		String fullName = firstName + " " + lastName;
		return fullName;
	}

	public String setReligion(String newReligion) {
		religion = newReligion;
		return religion;
	}
	
	// Method for trapping InputMismatchException error on integers:
	static int intTry(String message) {
		int response;
		while (true) {
			try {
				System.out.print(message);
				response = userinput.nextInt();
				userinput.nextLine();
				return response;
			} 
			catch (InputMismatchException e) {
				System.out.println("Please enter a valid integer number (no decimal point).");
				userinput.nextLine();
				continue;
			}
		}
	}
	
	// Method for trapping InputMismatchException error on doubles:
	static double doubleTry(String message) {
		double response;
		while (true) {
			try {
				System.out.print(message);
				response = userinput.nextDouble();
				userinput.nextLine();
				return response;
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number.");
				userinput.nextLine();
				continue;
			}
		}
	}
}

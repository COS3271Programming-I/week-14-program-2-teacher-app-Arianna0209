package week14;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TeacherAPP {
static Scanner userinput = new Scanner(System.in);
	
	// Method for ensuring that a user can only answer "yes" or "no" to a yes or no question:
	static String yesOrNo(String message) {
		String response;
		while (true) {
			System.out.print(message);
			response = userinput.nextLine();
			response = response.toLowerCase();
			if (response.equals("yes") || response.equals("no")) {
				return response;
			}
			else {
				System.out.println("Please enter \"yes\" or \"no\".");
				continue;
			}
			
		}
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
		
	// Method for ensuring that an entered integer is between a certain range:
	static int intTryRange(String message, int start, int end) {
		int validNumber;
		while (true) {
			validNumber = intTry(message);
			if (validNumber >= start && validNumber <= end) {
				return validNumber;
			}
			else {
				System.out.format("Please enter a number between %d and %d.\n", start, end);
				continue;
			}
		}
	}
	
	
	public static void main(String[] args) throws InterruptedException {
		// Tell the user what the program does:
		System.out.println("This program allows you to enter information about a regular person, student, or teacher"
				+ "\nand then choose activities for them.");
		
		// Ask the user how many people they would like to make:
		int numOfPeople = intTryRange("\nHow many people would you like to input information about? You can enter up to six. ",
				1, 6);
		
		// Make the people
		Person[] people = new Person[numOfPeople];
		for (int count = 0; count < numOfPeople; count++) {
			System.out.print("\nWould you like to enter a regular person (p), a student (s), or a teacher (t)? "
					+ "Enter \"p\", \"s\", or \"t\": ");
			int valid = 0;
			while (valid == 0) {
				String type = userinput.nextLine();
				type = type.toLowerCase();
				System.out.println();
				if (type.equals("p")) {
					people[count] = new Person();
					valid = 1;
				}
				else if (type.equals("s")) {
					people[count] = new Student();
					valid = 1;
				}
				else if (type.equals("t")) {
					people[count] = new Teacher();
					valid = 1;
				}
			}
		}
		
		// Print the people: 
		System.out.println("\nHere are your people:");
		for (int count = 0; count < numOfPeople; count++) {
			System.out.format("Person %d: %s %s, age %d, %s\n", (count+1), people[count].firstName, people[count].lastName,
					people[count].age, people[count].profession);
		}
		
		// Ask the user if they would like to perform any actions with their person:
		String anotherAction = yesOrNo("\nWould you like to perform any actions with any of your people? ");
		while (anotherAction.equals("yes")) {
			// Ask the user which person they would like to have perform actions:
			int selectedPerson = (intTryRange(String.format("Which person would you like to have perform actions? Enter their number, from 1 to %d: ", 
					numOfPeople ), 1, numOfPeople)) - 1;
			
			// Tell the user what they can have the person do:
			if ((people[selectedPerson].profession).equals("student")) {
				Thread.sleep(500);
				System.out.println("\nYour person can do the following things:"
						+ "\n1. Say a greeting"
						+ "\n2. Say a prayer"
						+ "\n3. Take a nap"
						+ "\n4. Eat something"
						+ "\n5. See full name"
						+ "\n6. Change their religion"
						+ "\n7. Go to class"
						+ "\n8. Print information about themself");
				
				// Have them choose something:
				int choice = intTryRange("\nType the number of the thing you would like them to do: ", 1, 7);
				
				// Run the method that corresponds with their choice:
				if (choice == 1) {
					people[selectedPerson].greeting();
				}
				else if (choice == 2) {
					people[selectedPerson].prayer();
				}
				else if (choice == 3) {
					people[selectedPerson].nap();
				}
				else if (choice == 4) {
					people[selectedPerson].eat();
				}
				else if (choice == 5) {
					System.out.println("\nYour person's full name is " + people[selectedPerson].getFullName()); 
				}
				else if (choice == 6) {
					System.out.println("\nWhat would you like to change your person's religion to? ");
					String changedReligion = userinput.nextLine();
					people[selectedPerson].setReligion(changedReligion);
				}
				else if (choice == 7) {
					((Student) people[selectedPerson]).goToClass();
				}
				else if (choice == 8) {
					people[selectedPerson].print();
				}
				
				// Ask the user if they would like to perform another task:
				anotherAction = yesOrNo("\nWould you like to perform another task? Enter \"yes\" or \"no\": ");
			}
			else if ((people[selectedPerson].profession).equals("teacher")) {
				Thread.sleep(500);
				System.out.println("\nYour person can do the following things:"
						+ "\n1. Say a greeting"
						+ "\n2. Say a prayer"
						+ "\n3. Take a nap"
						+ "\n4. Eat something"
						+ "\n5. See full name"
						+ "\n6. Change their religion"
						+ "\n7. Grade a paper"
						+ "\n8. Print information about themself");
				
				// Have them choose something:
				int choice = intTryRange("\nType the number of the thing you would like them to do: ", 1, 7);
				
				// Run the method that corresponds with their choice:
				if (choice == 1) {
					people[selectedPerson].greeting();
				}
				else if (choice == 2) {
					people[selectedPerson].prayer();
				}
				else if (choice == 3) {
					people[selectedPerson].nap();
				}
				else if (choice == 4) {
					people[selectedPerson].eat();
				}
				else if (choice == 5) {
					System.out.println("\nYour person's full name is " + people[selectedPerson].getFullName()); 
				}
				else if (choice == 6) {
					System.out.println("\nWhat would you like to change your person's religion to? ");
					String changedReligion = userinput.nextLine();
					people[selectedPerson].setReligion(changedReligion);
				}
				else if (choice == 7) {
					((Teacher) people[selectedPerson]).gradePaper();
				}
				else if (choice == 8) {
					people[selectedPerson].print();
				}
				
				// Ask the user if they would like to perform another task:
				anotherAction = yesOrNo("\nWould you like to perform another task? Enter \"yes\" or \"no\": ");
			}
			else {	
				// Tell the user what they can have the person do:
				Thread.sleep(500);
				System.out.println("\nYour person can do the following things:"
						+ "\n1. Say a greeting"
						+ "\n2. Say a prayer"
						+ "\n3. Take a nap"
						+ "\n4. Eat something"
						+ "\n5. See full name"
						+ "\n6. Change their religion"
						+ "\n7. Print information about themself");
				
				// Have them choose something:
				int choice = intTryRange("\nType the number of the thing you would like them to do: ", 1, 7);
				
				// Run the method that corresponds with their choice:
				if (choice == 1) {
					people[selectedPerson].greeting();
				}
				else if (choice == 2) {
					people[selectedPerson].prayer();
				}
				else if (choice == 3) {
					people[selectedPerson].nap();
				}
				else if (choice == 4) {
					people[selectedPerson].eat();
				}
				else if (choice == 5) {
					System.out.println("\nYour person's full name is " + people[selectedPerson].getFullName()); 
				}
				else if (choice == 6) {
					System.out.println("\nWhat would you like to change your person's religion to? ");
					String changedReligion = userinput.nextLine();
					people[selectedPerson].setReligion(changedReligion);
				}
				else if (choice == 7) {
					people[selectedPerson].print();
				}
				
				// Ask the user if they would like to perform another task:
				anotherAction = yesOrNo("\nWould you like to perform another task? Enter \"yes\" or \"no\": ");
			}
		}
		
		// If the user ends the program, let them know:
		System.out.println("Program Ended.");
	}
}


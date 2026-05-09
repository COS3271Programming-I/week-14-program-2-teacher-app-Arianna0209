package week14;

public class Student extends Person {
	protected String major;
	protected String classRank;
	protected String studentEmail;
	
	public Student () {
		profession = "student";
		System.out.print("Major: ");
		major = userinput.nextLine();
		System.out.print("Class Rank: ");
		classRank = userinput.nextLine();
		System.out.print("Student Email: ");
		studentEmail = userinput.nextLine();
	}
	
	public void goToClass () {
		System.out.println("I am on the way to my " + major + " class, which lasts an hour.");
	}

	@Override
	public void eat() throws InterruptedException {
		System.out.println("Hmm I'm hungry, I should eat something.");
		System.out.println("The most affordable options are fast food - McDonalds and Culver's are nearby,"
				+ "\nOr I can make an easy homemade meal like buttered noodles or a sandwich."
				+ "\nWhich should I choose? ");
		String FoodToEat = userinput.nextLine();
		System.out.println("Yum! That " + FoodToEat + " was delicious!");
	}
	
	@Override
	public void print () {
		super.print();
		System.out.println("Major: " + major);
		System.out.println("Class Rank: " + classRank);
		System.out.println("Student Email: " + studentEmail);
	}
}

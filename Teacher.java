package week14;

public class Teacher extends Person {
	protected String courseTeaching;
	protected String schoolTeachingAt;
	
	public Teacher () {
		profession = "teacher";
		System.out.print("Course teaching: ");
		courseTeaching = userinput.nextLine();
		System.out.print("School teaching at: ");
		schoolTeachingAt = userinput.nextLine();
	}
	
	public void gradePaper () throws InterruptedException {
		System.out.println("\nNow it's time to grade a paper");
		int grade = (int)(Math.random() * 5) + 1;
		Thread.sleep(500);
		if (grade == 1) {
			System.out.println("This paper did not meet any of the requirements unfortunately, so I must give it an F.");
		}
		else if (grade == 2) {
			System.out.println("This paper did not meet all of the requirements, so I must give it a D.");
		}
		else if (grade == 3) {
			System.out.println("This paper just barely met the requirements, but it is still lacking, so I'll give it a C.");
		}
		else if (grade == 4) {
			System.out.println("This paper is good and met the requirements, but there's still room for improvement. I'll grade it a B.");
		}
		else if (grade == 5) {
			System.out.println("This paper was great and met all of the requirements, I think it deserves an A.");
		}
	}
	
	@Override
	public void print () {
		super.print();
		System.out.println("Course teaching: " + courseTeaching);
		System.out.println("School teaching at: " + schoolTeachingAt);
	}
}

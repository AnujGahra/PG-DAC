import java.util.Scanner;

class GradingSyystem{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Welcome to Grading System");
		System.out.print("Enter Your marks: ");
		int marks = scanner.nextInt();
		int grade = marks/10;

		if(marks > 100){
			System.out.println("Please Enter valid Marks between 1 to 100.");
			return;
		}

		switch(grade) {
		case 10:
		case 9:
			System.out.println("Grade A");
			break;
		case 8:
			System.out.println("Grade B");
			break;
		case 7:
			System.out.println("Grade C");
			break;
		case 6:
			System.out.println("Grade D");
			break;
		case 5:
		case 4:
		case 3:
		case 2:
		case 1:
			System.out.println("Your are Failed");
			break;
		default:
			System.out.println("Try Again!");

		}
	}
}
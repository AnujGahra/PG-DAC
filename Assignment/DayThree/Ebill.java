// import java.util.Scanner;

class Ebill {
	public static void main(String[] args) {
		// Scanner scanner = new Scanner(System.in);
		System.out.println("welcome to Calculation of Electricity Bill.");
		int randomNum = (int)(Math.random() * 1000) + 1;

		int randCase = randomNum/100;
		

		switch(randCase){
		case 10:
		case 9:
		case 8:
		case 7:
		case 6:
		case 5:
		case 4:
		case 3:
			System.out.println("Your Electricity Unit is " + randomNum + " and Your total bill Amount is RS " + randomNum * 8);
			break;
		case 2:
			System.out.println("Your Electricity Unit is " + randomNum + " and Your total bill Amount is RS " + randomNum * 7);
			break;
		case 1:
			System.out.println("Your Electricity Unit is " + randomNum + " and Your total bill Amount is RS " + randomNum * 6);
			break;
		case 0:
			System.out.println("Your Electricity Unit is " + randomNum + " and Your total bill Amount is RS " + randomNum * 5);
			break;
		default:
			System.out.println("Please Try Again!!");
		}
	}
}
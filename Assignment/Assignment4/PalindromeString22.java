import java.util.Scanner;

class PalindromeString22{
	public static void main(String[] args) {
		System.out.println("Welcome to check String Palindrome.");
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = scanner.nextLine();

		String reversed  = "";
		for(int i = str.length() - 1; i>=0; i--){
			reversed += str.charAt(i);
		}
		if(str.equals(reversed)) {
			System.out.println(str + " is Palindrome String.");
		} else {
			System.out.println(str + " is not Palindrome String.");
		}
	}
}
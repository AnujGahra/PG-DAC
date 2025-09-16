import java.util.Arrays;
import java.util.Scanner;

class NthLargestAndSmall {
	public static void main(String[] args) {
		System.out.println("*** Welcome to find nth largest and smallest number ***");
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = scanner.nextInt();

		int[] arr = {23, 45, 12, 56,78};
		Arrays.sort(arr);
		for(int i =0; i<arr.length; i++){
			System.out.print(arr[i] + " ");
		}
		System.out.println();

		for(int i =0; i<arr.length; i++){
			if((i+1) == num)
				System.out.println(num + "th largest number is: " + arr[i]);

		}
	}
}
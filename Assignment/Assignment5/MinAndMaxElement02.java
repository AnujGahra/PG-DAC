// find min and max element in array
import java.util.Scanner;

class MinAndMaxElement02{
	public static void main(String[] args) {
		System.out.println("Welcome to find min and max element in given array");
		Scanner scanner = new Scanner(System.in);
		// Take input from user for array length
		System.out.print("Enter a number: ");
		int n = scanner.nextInt();

		int[] arr = new int[n];

		// Take input array from user
		System.out.println("Enter " + n + " element");
		for(int i=0; i<n; i++){
			System.out.print("Enter the " + (i+1) + " element of Array: ");
			arr[i] = scanner.nextInt();
		}

		// print array
		for(int i=0; i<n; i++){
			System.out.print(arr[i]+ " ");
			
		}
		System.out.println();

		int min = arr[0];

		// loop for min element
		for(int i=0; i<n; i++){
			if(arr[i] < min){
				min = arr[i];
			}
			
		}
		System.out.println("Min Element is: " + min);


		// loop for find max element
		int max = arr[0];

		for(int i=0; i<n; i++){
			if(arr[i] > max){
				max = arr[i];
			}
			
		}
		System.out.println("Min Element is: " + max);


	}
}
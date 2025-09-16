import java.util.Scanner;

public class SumAndAvg01{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take size of array
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0;

        // Input array elements and calculate sum
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
        	System.out.print("Enter " + (i+1) + " integers: ");
            arr[i] = sc.nextInt();
            sum += arr[i];        // add to sum while reading
        }

        // Calculate average
        double avg = (double) sum / n;

        // Output results
        System.out.println("Sum of array elements = " + sum);
        System.out.println("Average of array elements = " + avg);

        sc.close();
    }
}

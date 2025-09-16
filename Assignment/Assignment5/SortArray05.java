import java.util.Arrays;

class SortArray05{
	public static void main(String[] args) {
		System.out.println("*** Welcome to Reverse element of Array. ***");

		int[] arr = {23, 45, 56, 78, 90};

		Arrays.sort(arr ); // sort is predefine function

		for(int i=0; i<arr.length; i++){
			System.out.print(arr[i] + " ");
		}
	}
}
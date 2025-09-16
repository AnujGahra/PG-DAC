// first half and second half sum
// nth largest/smallest
// add to matrix and product and diagonal

class SumOfHalfSecondHalf07 {
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5};
		int sumFirstHalf = 0;
		int sumSecondHalf = 0;

		for (int i = 0; i<=(arr.length)/2; i++) {
			sumFirstHalf += arr[i];
		}

		System.out.println("Sum of first half array is: " + sumFirstHalf);

		for (int i = (arr.length/2) + 1; i<arr.length; i++) {
			sumSecondHalf += arr[i];
		}

		System.out.println("Sum of second half array is: " + sumSecondHalf);


	}
}
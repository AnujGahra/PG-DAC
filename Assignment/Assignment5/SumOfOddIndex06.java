// find the sum of squares of odd index values.

class SumOfOddIndex06 {
	public static void main(String[] args) {
		int sum = 0;

		int[] arr = {1, 2, 3, 4, 5};

		for(int i = 0; i<arr.length; i++){
			if(i%2 != 0){
				sum += (arr[i] * arr[i]);
							}
		}
		System.out.println("The sum of squares of odd index values is: " + sum);
	}
}
// Write a program to calculate the sum of all numbers from 1 To 100.
class Sum {
	public static void main(String[] args) {
		System.out.println("***Print sum of all numbers from 1 To 100 ***");

		int sum = 0;
		for(int i = 0; i<100; i++){
			sum+=i;
		}
		System.out.println("Sum of All Numbers from 1 To 100 is " + sum);
	}
}
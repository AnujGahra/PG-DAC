// Write a program to find the sum of all odd numbers between 1 and 50.

class SumOfOddNum{
	public static void main(String[] args) {
		System.out.println("Welcome to find sum of all odd number between 1 to 50.");

		int sum = 0;
		for(int i = 1; i<50; i = i + 2){ // 
			sum += i;
		}

		System.out.println("Sum of Odd Number is " + sum);



	}

}
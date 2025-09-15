class NumberCheck{
	public static void main(String[] args) {
		System.out.println("Welcome to Check Number is Positive, Negative, Zero Program");
		int num = Integer.parseInt(args[0]);
		if(args.length < 1) {
			System.out.println("Please Enter a Number as command-line arguments.");
			return;
		}
		if(num > 0)
			System.out.println("Your Number is Positive.");
		else if (num < 0 )
			System.out.println("Your Number is Negative.");
		else 
			System.out.println("Your Number is Zero.");
			
		
	}
}
class LeapYear{
	public static void main(String[] args) {
		System.out.println("Welcome to check LeapYear Program.");
		int Year = Integer.parseInt(args[0]);
		if((Year % 400 == 0) || (Year % 4 == 0 && Year % 100 != 0)) {
			System.out.println("Your Year is a LeapYear.");
		} else {
			System.out.println("Your Number is not LeapYear.");
		}
	}
}
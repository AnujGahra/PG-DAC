class SwitchWeek {
	public static void main(String[] args) {
		System.out.println("Welcome to Switch Statement.");

		if (args.length == 0) {
            System.out.println("Please provide a number as a command line argument.");
            return;
        }

        int num = Integer.parseInt(args[0]);
        weekDay(num);


	}

	public static void weekDay(int num) {
		switch(num) {
		case 0:
			System.out.println("Sunday");
			break;
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("Thrusday");
			break;
		case 5:
			System.out.println("Friday");
			break;
		case 6:
			System.out.println("Saturday");
			break;
		default:
			System.out.println("Please Enter a valid number between 0 to 6.");

		}
	}
}
class TrafficLight {
	public static void main(String[] args) {
		System.out.println("Welcome to Traffic Light Singal.");

		if (args.length == 0) {
            System.out.println("Please provide a string as a command line argument.");
            return;
        }


		String str = args[0];
		trafficLight(str);
	}

	public static void trafficLight(String str) {
		switch(str) {
		case "Red":
			System.out.println("Please Stop.");
			break;
		case "Yellow":
			System.out.println("Please Wait.");
			break;
		case "Green":
			System.out.println("Please Go.");
			break;
		default:
			System.out.println("Please Enter Valid String (Red/Yellow/Green)");
		}
	}
}
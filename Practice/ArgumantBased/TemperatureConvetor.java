class TemperatureConvetor {
	public static void main(String[] args) {
		System.out.println("Welcome to Convert a temperature from Celsius to Fahrenheit.");

		if (args.length < 1) {
            System.out.println("Please provide Celsius temperature as command-line arguments.");
            return;
        }

        float C = Integer.parseInt(args[0]);
        float Fahrenheit = (C * 9/5) + 32;

        System.out.println(Fahrenheit);
	}
}
class AreaOfCircle {
	public static void main(String[] args) {
		System.out.println("Calculate the area of a circle given its radius by Argument.");

		if (args.length < 1) {
            System.out.println("Please provide the radius as command-line arguments.");
            return;
        }
        
        float PI = 3.1415929f;
        float r = Integer.parseInt(args[0]);
        float Area = PI * r * r;
        System.out.println("The Area of circle is " + Area);

}
}
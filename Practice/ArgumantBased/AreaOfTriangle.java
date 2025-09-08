class AreaOfTriangle {
    public static void main(String[] args) {
        System.out.println("Compute the area of a triangle using Heron's formula.");

        if (args.length < 3) {
            System.out.println("Please provide the three sides (a, b, c) as command-line arguments.");
            return;
        }

        double a = Double.parseDouble(args[0]);
        double b = Double.parseDouble(args[1]);
        double c = Double.parseDouble(args[2]);

        // Check for valid triangle condition
        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Invalid triangle sides. The sum of any two sides must be greater than the third side.");
            return;
        }

        double s = (a + b + c) / 2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        System.out.println("The area of the triangle is: " + area);
    }
}

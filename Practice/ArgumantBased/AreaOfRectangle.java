package Practice.ArgumantBased;

class AreaOfRectangle {
    public static void main(String[] args) {
        System.out.println("Welcome to Calculate the area of a rectangle.");

        if (args.length < 2) {
            System.out.println("Please provide length and breadth as command-line arguments.");
            return;
        }

        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int area = a * b;

        System.out.println("The Area of Rectangle is " + area);
    }
}

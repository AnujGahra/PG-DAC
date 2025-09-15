class Calculator {
    public static void main(String[] args) {
        System.out.println("Welcome to Switch Statement.");

        if (args.length < 3) {
            System.out.println("Please provide two numbers and an operator as command line arguments.");
            return;
        }

        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);
        char operator = args[2].charAt(0);

        calculate(num1, num2, operator);
    }

    public static void calculate(int a, int b, char ch) {
        switch (ch) {
            case '+':
                System.out.println("Addition of " + a + " and " + b + " is " + (a + b));
                break;
            case '-':
                System.out.println("Subtraction of " + a + " and " + b + " is " + (a - b));
                break;
            case 'x':
                System.out.println("Multiplication of " + a + " and " + b + " is " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Division of " + a + " and " + b + " is " + (a / b));
                } else {
                    System.out.println("Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Please enter a valid operator (+, -, x, /).");
        }
    }
}

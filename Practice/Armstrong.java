import java.util.Scanner;

class Armstrong {
    public static void main(String[] args) {
        System.out.println("Armstrong number");
        Scanner sc = new Scanner(System.in);

        System.out.print("Please Enter the number: ");
        int num = sc.nextInt();

        boolean isArmstrong = isArmstrong(num);
        if (isArmstrong) {
            System.out.println("Your number is Armstrong");
        } else {
            System.out.println("Your number is not Armstrong");
        }

        sc.close();
    }

    public static boolean isArmstrong(int num) {
        int digits = noOfDigits(num);
        System.out.println("No Of Digits:" + digits);
        int finalNumber = 0;
        int original = num; // store original number

        while (num > 0) {
            int lastDigit = num % 10;
            num /= 10;
            finalNumber += pow(lastDigit, digits); // FIX: use digits
        }

        return finalNumber == original; // compare with original number
    }

    public static int pow(int num1, int num2) { // FIX: added int type for num2
        int result = 1;
        int i = 0;
        while (i < num2) {
            result *= num1;
            i++;
        }
        System.out.println("Pow of " + num1 + "is " + result);
        return result;
    }

    public static int noOfDigits(int num) {
        int digits = 0;
        while (num > 0) {
            digits++;
            num /= 10;
        }
        return digits; // FIX: return digits
    }
}

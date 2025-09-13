// 16. Write a program to print the ASCII values of all lowercase alphabets.

public class LowercaseASCII {
    public static void main(String[] args) {
        System.out.println("Lowercase letters and their ASCII values:");
        for (char ch = 'a'; ch <= 'z'; ch++) {
            System.out.println(ch + " : " + (int) ch);
        }
    }
}

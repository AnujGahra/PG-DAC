class VowelConsonant {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a character as a command line argument.");
            return;
        }

        char ch = args[0].charAt(0); // take first character from command line input

        // Convert to lowercase for easier checking
        ch = Character.toLowerCase(ch);

        if (ch >= 'a' && ch <= 'z') { // ensure it's an alphabet
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("The character '" + ch + "' is a Vowel.");
            } else {
                System.out.println("The character '" + ch + "' is a Consonant.");
            }
        } else {
            System.out.println("The input is not an alphabet.");
        }
    }
}

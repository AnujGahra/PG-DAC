public class RandomNumberExample {
    public static void main(String[] args) {
        
        int randomNum = (int)(Math.random() * 10) + 1;

        System.out.println("Random number between 1 and 10: " + randomNum);
    }
}

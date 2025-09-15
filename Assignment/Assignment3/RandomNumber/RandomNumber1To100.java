class RandomNumber1To100 {
	public static void main(String[] args) {
		int randomNum = (int)(Math.random() * 100) + 1;

        System.out.println("Random number between 1 and 100: " + randomNum);
	}
}
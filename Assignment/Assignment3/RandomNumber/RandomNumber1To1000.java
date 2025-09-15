class RandomNumber1To1000 {
	public static void main(String[] args) {
		int randomNum = (int)(Math.random() * 1000) + 1;
        System.out.println("Random number between 1 and 1000: " + randomNum);

	}
}
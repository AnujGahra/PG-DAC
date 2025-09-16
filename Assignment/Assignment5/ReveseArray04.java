class ReveseArray04{
	public static void main(String[] args) {
		System.out.println("*** Welcome to Reverse element of Array. ***");

		int[] arr = {23, 45, 56, 78, 90};

		for(int i=arr.length - 1; i>=0; i--){
			System.out.print(arr[i] + " ");
		}
	}
}
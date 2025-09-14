import java.util.Scanner;

class IncometaxCalc{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in); // for Read input
		System.out.println("*********Welcome to Income Tax Calculation**********");
		System.out.print("Please Enter Your Annual Salary: ");
       long salary=scanner.nextLong();
       if(salary<=250000){
       	System.out.println("Your tax is "+ salary*0);
       }else if(salary>250000 && salary<=500000){
       	System.out.println("Your tax is "+ salary*0.05);
       }
       else if(salary>500000 && salary<=1000000){
       	System.out.println("Your tax is "+ salary*0.2);
       }
       else{
       		System.out.println("Your tax is "+ salary*0.3);
       }

}
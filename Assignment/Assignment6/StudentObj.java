// Define a class of type Student that has rollno, name and age as private data members.
// Define SetData() and GetData() as public member functions with appropriate functionality. Write
// a program that declares 2 student objects, initializes the first at run-time and second by reading
// from console, and then displays both student’s data.

import java.util.Scanner;
class StudentObj{
    private  int rollno;
    private  String name;
    private int age;




     public void setData(int rollno, String name, int age){
        this.rollno = rollno;
        this.name = name;
        this.age = age;
   
    }
    public void setData(){ // using setter method
    	Scanner scanner = new Scanner(System.in);
    	System.out.print("Enter roll no: ");
    	rollno = scanner.nextInt();

    	System.out.print("Enter name: ");
    	name = scanner.next();  

    	System.out.print("Enter age: ");
    	age = scanner.nextInt();
    }


    public void getData(){ // getter
        System.out.println(rollno + "  "+ name + "  " + age );
    }
    public static void main(String[] args){
        StudentObj s1 = new StudentObj(); // make a object1
        s1.setData(1,"Jonny",22);
        s1.getData();
        StudentObj s2 = new StudentObj();
        s2.setData();
        s2.getData();


}
}

// Constructor Overloading: Extend the Person class from the previous problem and add
// multiple constructors (default, parameterized, etc.) to initialize the attributes. Also, include a
// method to display the details.
// Constructor Overloading example


public class PersonExtend  {
    String name;
    int age;
    String country;

    // Default constructor
    public PersonExtend() {
        this.name = "Unknown";
        this.age = 0;
        this.country = "Unknown";
    }

    // Parameterized constructor (name, age, country)
    public PersonExtend(String name, int age, String country) {
        this.name = name;
        this.age = age;
        this.country = country;
    }

    // Parameterized constructor (name, age)
    public PersonExtend(String name, int age) {
        this.name = name;
        this.age = age;
        this.country = "Unknown";
    }

    public void getData() {
        System.out.println(name + " " + age + " " + country);
    }

    public static void main(String[] args) {
        PersonExtend p1 = new PersonExtend("Anuj", 23, "INDIA"); // first Object
        p1.getData();

        PersonExtend p2 = new PersonExtend("Nikk", 22); // second Object
        p2.getData();

        PersonExtend p3 = new PersonExtend();
        p3.getData();
    }
}

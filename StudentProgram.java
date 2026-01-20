class Student {

    String name;
    int age;
    String course;

    // Constructor
    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Method to display student information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println();
    }
}

public class StudentProgram {

    public static void main(String[] args) {

        System.out.println("Student Information");
        System.out.println("-------------------");

        // Creating Student objects
        Student student1 = new Student("Apple Sebios", 20, "BSIT");
        Student student2 = new Student("Wakwak Santos", 21, "BSCS");

        // Displaying student information
        student1.displayInfo();
        student2.displayInfo();
    }
}

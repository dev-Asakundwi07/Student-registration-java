import java.util.Scanner;   // needed to read keyboard input

public class StudentMain{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student number: ");
        String studentNumber = input.nextLine();

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter age: ");
        int age = input.nextInt();
        
		input.nextLine();            // clears the leftover Enter key (see note below)

        System.out.print("Enter course: ");
        String course = input.nextLine();

        // Create the student from what the user typed
        Student s1 = new Student(studentNumber, name, age, course);

        System.out.println();
        s1.displayDetails();

        input.close();
    }
}
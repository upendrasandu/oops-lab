import java.util.Scanner;

class lab2b {
    public static void main(String args[]) {

        Scanner input = new Scanner(System.in);

        // Student Roll No. & Name
        System.out.print("Enter student roll no.: ");
        String roll_number = input.next();

        System.out.print("Enter student name: ");
        String s_name = input.next();

        // Input marks
        System.out.print("Enter Maths marks: ");
        int maths = input.nextInt();

        System.out.print("Enter Physics marks: ");
        int physics = input.nextInt();

        System.out.print("Enter Java marks: ");
        int java = input.nextInt();

        // Calculate total marks & percentage
        int total = maths + physics + java;
        double percentage = (total / 300.0) * 100;

        // Display report card
        System.out.println("Student Report Card");
        System.out.println("Roll Number: " + roll_number);
        System.out.println("Student name: " + s_name);
        System.out.println("Maths marks: " + maths);
        System.out.println("Physics marks: " + physics);
        System.out.println("Java marks: " + java);
        System.out.println("Total marks: " + total);
        System.out.println("Percentage: " + percentage + "%");

        // Check pass or fail
        if (maths >= 40 && physics >= 40 && java >= 40) {
            System.out.println("You are successfully passed");
        } else {
            System.out.println("Sorry, you are failed");
        }

        input.close();
    }
}
package OOps.Array;

import java.util.Scanner;
// imported the scanner to take the input from the terminal
public class Main {

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter student name:");
        String name= sc.nextLine();
        //taking the input for name
        Student student=new Student(name);
        //createing the classStudent
        System.out.println("Enter marks for 5 subjects:");

        int[] marks=new int[5];
        //id array with 5 initial element 0
        //run the loop for 5 time because we know the exact subject want to get
        for (int i = 0; i < 5; i++) {
            //loop run up to less than 5
            System.out.print("Subject "+(i+1));
            //to print string aswelas the{ (i=0)+1 } then it i++
            System.out.print(": ");
            // marks take the integer input and stored in the index value th position
            marks[i]=sc.nextInt();
        }
        // setting marks to student
        student.setMarks(marks);

        Teacher teacher=new Teacher();
        //create the teacher class
        teacher.setStudent(student);
        System.out.println("===============Student Mark=======================");
        System.out.println("Student:"+student.getName());
        student.displayMarks();
        System.out.println();
        System.out.println("Total: "+ teacher.calculateTotal());
        System.out.println("Average: "+ teacher.calculateAverage());
        teacher.isPassed();
    }
}

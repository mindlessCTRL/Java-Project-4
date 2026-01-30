import java.util.Scanner;
import java.io.*;

// Project 4
// StudentGradeEntry.java
// Written by: Marcus Lane
// Date: 12/9/25

public class StudentGradeEntry {

    public static void main(String[] args) throws IOException {

        Scanner keyboard = new Scanner(System.in);

        String name;
        int studentID;
        char category;
        char moreStudents;

        System.out.println("Greetings Faculty!");

        do {
            writeToFile("");
            writeToFile("Student Grade Report:");
            writeToFile("-------------------------------------------------------");

            // Create Student object
            Student newStudent = new Student();

            System.out.print("Enter student's first and last name: ");
            name = keyboard.nextLine();
            newStudent.setName(name);
            writeToFile("Student name: " + name);

            System.out.print("Enter student's ID: ");
            studentID = keyboard.nextInt();
            newStudent.setStudentID(studentID);
            writeToFile("Student ID: " + studentID);

            System.out.print("Do you wish to enter a grade category? (y/n): ");
            category = keyboard.next().charAt(0);

            while (category != 'y' && category != 'Y' && category != 'n' && category != 'N') {
                System.out.print("Invalid input. Please enter 'y' or 'n': ");
                category = keyboard.next().charAt(0);
            }

            keyboard.nextLine();

            while (category == 'y' || category == 'Y') {

                System.out.println("\nType 1 for Training");
                System.out.println("Type 2 for Labs");
                System.out.println("Type 3 for Projects");
                System.out.println("Type 4 for Tests");
                System.out.print("Enter the grade category you wish to input: ");

                int categoryType = keyboard.nextInt();

                switch (categoryType) {

                    case 1:
                        writeToFile("");
                        writeToFile("Training Grades:");
                        for (int i = 0; i < 4; i++) {
                            System.out.print("Enter training grade #" + (i + 1) + ": ");
                            double grade = keyboard.nextDouble();
                            newStudent.setTrainingGrade(i, grade);
                            writeToFile("Training Grade #" + (i + 1) + ": " + grade);
                        }
                        writeToFile("Training Average: " + newStudent.getTrainingAverage());
                        break;

                    case 2:
                        writeToFile("");
                        writeToFile("Lab Grades:");
                        for (int i = 0; i < 4; i++) {
                            System.out.print("Enter lab grade #" + (i + 1) + ": ");
                            double grade = keyboard.nextDouble();
                            newStudent.setLabGrade(i, grade);
                            writeToFile("Lab Grade #" + (i + 1) + ": " + grade);
                        }
                        writeToFile("Lab Average: " + newStudent.getLabAverage());
                        break;

                    case 3:
                        writeToFile("");
                        writeToFile("Project Grades:");
                        for (int i = 0; i < 3; i++) {
                            System.out.print("Enter project grade #" + (i + 1) + ": ");
                            double grade = keyboard.nextDouble();
                            newStudent.setProjectGrade(i, grade);
                            writeToFile("Project Grade #" + (i + 1) + ": " + grade);
                        }
                        writeToFile("Project Average: " + newStudent.getProjectAverage());
                        break;

                    case 4:
                        writeToFile("");
                        writeToFile("Test Grades:");
                        for (int i = 0; i < 3; i++) {
                            System.out.print("Enter test grade #" + (i + 1) + ": ");
                            double grade = keyboard.nextDouble();
                            newStudent.setTestGrade(i, grade);
                            writeToFile("Test Grade #" + (i + 1) + ": " + grade);
                        }
                        writeToFile("Test Average: " + newStudent.getTestAverage());
                        break;

                    default:
                        System.out.println("Invalid selection. Try again.");
                }

                System.out.print("Do you want to enter another grade category? (y/n): ");
                category = keyboard.next().charAt(0);
            }

            double WEIGHTED_AVERAGE =
                    (newStudent.getTrainingAverage() * 0.10) +
                    (newStudent.getLabAverage() * 0.20) +
                    (newStudent.getProjectAverage() * 0.40) +
                    (newStudent.getTestAverage() * 0.30);

            writeToFile("-------------------------------------------------------");
            writeToFile(
                "Student " + newStudent.getName() +
                " (ID: " + newStudent.getStudentID() + 
                ") has a weighted average of " + WEIGHTED_AVERAGE
            );

            String letterGrade;
            if (WEIGHTED_AVERAGE < 59.5)
                letterGrade = "F";
            else if (WEIGHTED_AVERAGE < 70)
                letterGrade = "D";
            else if (WEIGHTED_AVERAGE < 80)
                letterGrade = "C";
            else if (WEIGHTED_AVERAGE < 90)
                letterGrade = "B";
            else
                letterGrade = "A";

            writeToFile(name + "'s grade is " + letterGrade + ".");

            if (WEIGHTED_AVERAGE >= 59.5)
                writeToFile("Congratulations " + name + " passed the class!");
            else
                writeToFile(name + " failed the class.");

            keyboard.nextLine();

            System.out.print("Do you want to enter another student? (y/n): ");
            moreStudents = keyboard.nextLine().charAt(0);

        } while (moreStudents == 'y' || moreStudents == 'Y');

        System.out.println("Thank you Faculty for using my program!!");

        System.out.println("\n------ Student Grade Entry ------");

        Student temp = new Student();
        temp.readFromFile();
    }

    public static void writeToFile(String text) throws IOException {
        FileWriter file = new FileWriter("StudentGradeEntry.txt", true);
        PrintWriter outputFile = new PrintWriter(file);
        outputFile.println(text);
        outputFile.close();
    }
}

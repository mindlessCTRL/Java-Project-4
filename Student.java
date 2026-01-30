import java.io.File;
import java.util.Scanner;
import java.io.*;

// Marcus Lane
// Project 4
// Student.java
// 12-9-2025

public class Student {

    private String name;
    private int studentID;

    private double[] trainings = new double[4];     // 4 training grades
    private double[] labs = new double[4];          // 4 lab grades
    private double[] projects = new double[3];      // 3 project grades
    private double[] tests = new double[3];         // 3 test grades


    public void setName(String n) {
        name = n;
    }

    public void setStudentID(int id) {
        studentID = id;
    }

    public void setTrainingGrade(int i, double grade) {
        trainings[i] = grade;
    }

    public void setLabGrade(int i, double grade) {
        labs[i] = grade;
    }

    public void setProjectGrade(int i, double grade) {
        projects[i] = grade;
    }

    public void setTestGrade(int i, double grade) {
        tests[i] = grade;
    }


    public String getName() {
        return name;
    }

    public int getStudentID() {
        return studentID;
    }

    public double getTrainingGrade(int i) {
        return trainings[i];
    }

    public double getLabGrade(int i) {
        return labs[i];
    }

    public double getProjectGrade(int i) {
        return projects[i];
    }

    public double getTestGrade(int i) {
        return tests[i];
    }


    public double getTrainingAverage() {
        double total = 0;
        for (double t : trainings)
            total += t;
        return total / trainings.length;
    }

    public double getLabAverage() {
        double total = 0;
        for (double l : labs)
            total += l;
        return total / labs.length;
    }

    public double getProjectAverage() {
        double total = 0;
        for (double p : projects)
            total += p;
        return total / projects.length;
    }

    public double getTestAverage() {
        double total = 0;
        for (double t : tests)
            total += t;
        return total / tests.length;
    }


    public void readFromFile() throws IOException {
        File file = new File("StudentGradeEntry.txt");
        Scanner reader = new Scanner(file);

        while (reader.hasNextLine()) {
            System.out.println(reader.nextLine());
        }

        reader.close();
    }
}

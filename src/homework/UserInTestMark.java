package homework;

import java.util.Arrays;
import java.util.Scanner;

public class UserInTestMark {

    // Method to calculate and return percentage
    public static float Percentage(String studentName, float[] marks, float totalMarks, byte NoOfSubjects) {
        float totalPercentage = (totalMarks / (NoOfSubjects * 100)) * 100;
        System.out.println(studentName + "'s Marks: " + Arrays.toString(marks));
        System.out.println(" Total Marks: " + totalMarks);
        System.out.println(" Percentage: " + totalPercentage);
        return totalPercentage;
    }

    // Method to determine division based on percentage
    public static void Division(float percentage) {
        System.out.print(" Division: ");
        if (percentage >= 80) {
            System.out.println("Distinction");
        } else if (percentage >= 60) {
            System.out.println("First Division");
        } else if (percentage >= 45) {
            System.out.println("Second Division");
        } else if (percentage >= 32) {
            System.out.println("Passed");
        } else {
            System.out.println(" you have Failed");
        }
        System.out.println(); // adds an empty line for readability
    }

    // Summary method to find highest and lowest scorers
    public static void PrintHighLowSummary(String[] names, float[] percentages, int count) {
        float highest = -1, lowest = 101;
        String topStudent = "", bottomStudent = "";

        for (int i = 0; i < count; i++) {
            if (percentages[i] > highest) {
                highest = percentages[i];
                topStudent = names[i];
            }
            if (percentages[i] < lowest) {
                lowest = percentages[i];
                bottomStudent = names[i];
            }
        }

        System.out.println("=====  Final Summary =====");
        System.out.println(" Highest Percentage:" + topStudent + highest);
        System.out.println(" Lowest Percentage: "+ bottomStudent + lowest);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter total number of subjects: ");
        byte NoOfSubjects = in.nextByte();

        System.out.print("Enter number of students: ");
        int NoOfStudents = in.nextInt();
        in.nextLine(); // Clear buffer

        String[] studentNames = new String[NoOfStudents];
        float[] percentages = new float[NoOfStudents];

        for (int i = 0; i < NoOfStudents; i++) {
            System.out.print("\nEnter name of student " + (i + 1) + ": ");
            String StudentName = in.nextLine();
            studentNames[i] = StudentName;

            float[] marks = new float[NoOfSubjects];
            float totalMarks = 0;

            for (int j = 0; j < NoOfSubjects; j++) {
                while (true) {
                    System.out.print("Enter marks for subject " + (j + 1) + ": ");
                    float mark = in.nextFloat();
                    if (mark >= 0 && mark <= 100) {
                        marks[j] = mark;
                        totalMarks += mark;
                        break;
                    } else if (mark <35) {
                        System.out.println(" You have Failed!");
                        break;
                    } else {
                        System.out.println(" Invalid! Please enter marks between 0 and 100.");
                    }
                }
            }

            in.nextLine(); // Clear buffer
            float percent = Percentage(StudentName, marks, totalMarks, NoOfSubjects);
            percentages[i] = percent;
            Division(percent);
        }

        PrintHighLowSummary(studentNames, percentages, NoOfStudents);

        in.close();
    }
}

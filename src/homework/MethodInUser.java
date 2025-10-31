package homework;

import java.util.Arrays;
import java.util.Scanner;

public class MethodInUser {
    public static float CalculatePercentage(float TotalMarks, byte NoOfSubjects) {
        return (TotalMarks /(NoOfSubjects * 100))*100;
    }
    public static void Displayresults(String SName, float[] Marks, float TotalMarks, float Percentage){
        System.out.println(SName+ "'s Marks are : " + Arrays.toString(Marks));
        System.out.println(SName+ "'s Total Marks are : " + TotalMarks);
        System.out.println(SName+ "'s Percentage is : " + Percentage);
        System.out.println(" Division Secured");
        if (Percentage >= 85) {
            System.out.println(" Distinction ");
        } else if (Percentage >= 60) {
            System.out.println(" First Division ");
        } else if (Percentage >= 45) {
            System.out.println(" Second Division ");
        } else if (Percentage >= 32) {
            System.out.println(" You have Passed ");
        } else {
            System.out.println(" Sorry !!!!You have Failed!!!!! ");
        }
    }
    public static float[] EnteredMarks(byte NoOfSubjects){
        Scanner in = new Scanner(System.in);
        float[] marks = new float[NoOfSubjects];
        for (int j = 0; j < NoOfSubjects; j++) {
            while (true) {
                System.out.print("Enter marks for subject " + (j + 1) + ": ");
                float mark = in.nextFloat();
                if (mark >= 0 && mark <= 100) {
                    marks[j] = mark;
                    break;
                } else {
                    System.out.println(" !!!!!Invalid Marks!!!! Please enter marks between 0 and 100.");
                }
            }
        }
        return marks;
    }
    public static float TotalMarks(float[] marks){
        float totalMarks = 0;
        for (float mark : marks) {
            totalMarks += mark;
        }
        return totalMarks;
    }
    public static void SummaryReport(String[] SName, float[] Percentage, int NoOfStudents) {
        float highest = -1, lowest = 101;

        // Determine highest and lowest percentages
        for (float Percent : Percentage) {
            if (Percent > highest) {
                highest = Percent;
            }
            if (Percent < lowest) {
                lowest = Percent;
            }
        }

        System.out.println("Summary of the Report");

        // Identify students with the highest and lowest percentages
        for (int i = 0; i < NoOfStudents; i++) {
            if (Percentage[i] == highest) {
                System.out.println(SName[i] + " has the highest percentage");
            }
            if (Percentage[i] == lowest) {
                System.out.println(SName[i] + " has the lowest percentage");
            }
        }

        // List distinction holders
        System.out.println("Distinction Holders (>=80%):");
        for (int j = 0; j < NoOfStudents; j++) { // Renamed loop variable to 'j'
            if (Percentage[j] >= 80) {
                System.out.println("- " + SName[j] + " (" + Percentage[j] + "%)");
            }
        }

        // List students who failed
        System.out.println("Students Who Failed (<32%):");
        for (int k = 0; k < NoOfStudents; k++) { // Renamed loop variable to 'k'
            if (Percentage[k] < 32) {
                System.out.println("- " + SName[k] + " (" + Percentage[k] + "%)");
            }
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the number of subjects: ");
        byte NoOfSubjects = in.nextByte();
        in.nextLine();
        
        System.out.print("Enter the number of the student: ");
        int NoOfStudents = in.nextInt();
        in.nextLine();
        
        String[] SName = new String[NoOfStudents];
        float[] percentages = new float [NoOfStudents];

        for (int i = 0; i < NoOfStudents;i++){
            System.out.print("Enter the name of student " + (i+1) + ": ");
            SName[i] = in.nextLine();

            float[] marks = EnteredMarks(NoOfSubjects);
            float TotalMarks = TotalMarks(marks);
            float Percentage = CalculatePercentage(TotalMarks, NoOfSubjects);
            Displayresults(SName[i], marks, TotalMarks, Percentage);
        }
        SummaryReport(SName, percentages, NoOfStudents);

    }
}
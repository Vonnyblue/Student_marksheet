//public class hello {
//    public static void main(String[] args) {
////        int age = 10;
////        System.out.println(age);
//
//        //dataType[] arrayName = new dataType[size];
//        int age1 =40;
//        int age2 =28;
//        int age3 = 17;
//        int age4 = 16;
////        System.out.println(age1);
////        System.out.println(age2);
////        System.out.println(age3);
////        System.out.println(age4);
//
//        System.out.println(age1+"\n" + age2+"\n"+age3+"\n"+age4 +"\n");
//
//        int[] ages = new int[4]; //array declaration
//        ages[0] = 40;
//        ages[1] = 28;
//        ages[2] = 17;
//        ages[3] = 16;
//        System.out.println(ages[0] + "\n" + ages[1] + "\n" + ages[2] + "\n"  + ages[3] + "\n" );
//
//     int [] agez = {40, 28, 17, 16}; //array initialization
//        System.out.println(agez[0] + "\n" + agez[1] + "\n" + agez[2] + "\n" + agez[3] + "\n");
//
//        for(int index=0; index<3; index++){
//            System.out.println(index);
//        }
//
//        for(int index=0; index<ages.length; index++){
//            System.out.println(ages[index]);
//        }
//
//    }
//
import java.util.Scanner;

public class hello{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1️⃣ School info
        System.out.println("Enter the name of the school:");
        String schoolName = scanner.nextLine();

        System.out.println("Enter the name of the teacher:");
        String teacherName = scanner.nextLine();

        System.out.println("Enter the grade:");
        int grade = scanner.nextInt();

        System.out.println("Enter the year:");
        int year = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline

        // 2️⃣ Students and subjects
        System.out.println("Enter the number of students:");
        int studentsNo = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter the number of subjects:");
        int subjectsNo = scanner.nextInt();
        scanner.nextLine();

        String[] students = new String[studentsNo];
        String[] subjects = new String[subjectsNo];
        double[][] marks = new double[studentsNo][subjectsNo];
        double[] totalMarks = new double[studentsNo];
        String[] ranks = new String[studentsNo];

        // 3️⃣ Student names
        for (int i = 0; i < studentsNo; i++) {
            System.out.println("Enter the name of student " + (i + 1) + ":");
            students[i] = scanner.nextLine();
        }

        // 4️⃣ Subject names
        for (int j = 0; j < subjectsNo; j++) {
            System.out.println("Enter the name of subject " + (j + 1) + ":");
            subjects[j] = scanner.nextLine();
        }

        // 5️⃣ Enter marks
        for (int i = 0; i < studentsNo; i++) {
            System.out.println("\nEnter marks for " + students[i] + ":");
            double sum = 0;
            for (int j = 0; j < subjectsNo; j++) {
                System.out.print(subjects[j] + ": ");
                marks[i][j] = scanner.nextDouble();
                sum += marks[i][j];
            }
            totalMarks[i] = sum;
            ranks[i] = computeRank(sum); // compute rank immediately
        }

        // 6️⃣ Compute class statistics
        double[] subjectTotals = new double[subjectsNo];
        double[] subjectAverages = new double[subjectsNo];
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;

        for (int i = 0; i < studentsNo; i++) {
            // Count ranks
            switch (ranks[i]) {
                case "A": countA++; break;
                case "B": countB++; break;
                case "C": countC++; break;
                case "D": countD++; break;
                case "F": countF++; break;
            }
            // Subject totals
            for (int j = 0; j < subjectsNo; j++) {
                subjectTotals[j] += marks[i][j];
            }
        }
        for (int j = 0; j < subjectsNo; j++) {
            subjectAverages[j] = subjectTotals[j] / studentsNo;
        }

        // 7️⃣ Print formatted marksheet
        System.out.println("\n------------------ Marksheet ------------------");
        System.out.println("School: " + schoolName);
        System.out.println("Teacher: " + teacherName);
        System.out.println("Grade: " + grade + " | Year: " + year);
        System.out.println();

        // Print header
        System.out.printf("%-15s", "Student");
        for (int j = 0; j < subjectsNo; j++) {
            System.out.printf("%-10s", subjects[j]);
        }
        System.out.printf("%-10s%-10s%n", "Total", "Rank");

        // Print each student's marks, total and rank
        for (int i = 0; i < studentsNo; i++) {
            System.out.printf("%-15s", students[i]);
            for (int j = 0; j < subjectsNo; j++) {
                System.out.printf("%-10.2f", marks[i][j]);
            }
            System.out.printf("%-10.2f%-10s%n", totalMarks[i], ranks[i]);
        }

        // Print subject totals
        System.out.printf("%-15s", "Total");
        for (int j = 0; j < subjectsNo; j++) {
            System.out.printf("%-10.2f", subjectTotals[j]);
        }
        System.out.println();

        // Print subject averages
        System.out.printf("%-15s", "Average");
        for (int j = 0; j < subjectsNo; j++) {
            System.out.printf("%-10.2f", subjectAverages[j]);
        }
        System.out.println();

        // Print grade counts
        System.out.println("\nGrade Distribution:");
        System.out.println("A: " + countA);
        System.out.println("B: " + countB);
        System.out.println("C: " + countC);
        System.out.println("D: " + countD);
        System.out.println("F: " + countF);

        scanner.close();
    }

    // Helper method to compute rank based on total marks
    public static String computeRank(double total) {
        if (total >= 540.0) return "A";
        else if (total >= 480.0) return "B";
        else if (total >= 420.0) return "C";
        else if (total >= 360.0) return "D";
        else return "F";
    }
}


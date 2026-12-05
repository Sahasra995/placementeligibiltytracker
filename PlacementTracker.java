import java.util.Arrays;
import java.util.Scanner;

class Student implements Comparable<Student> {
    private int rollNumber;
    private String studentName;
    private double cgpa;
    private int aptitudeScore;

    public static final double MIN_CGPA = 7.5;

    public Student() {
        this.rollNumber = 0;
        this.studentName = "Unknown";
        this.cgpa = 0.0;
        this.aptitudeScore = 0;
    }

    public Student(int rollNumber, String studentName, double cgpa, int aptitudeScore) {
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.cgpa = cgpa;
        this.aptitudeScore = aptitudeScore;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getCgpa() {
        return cgpa;
    }

    public int getAptitudeScore() {
        return aptitudeScore;
    }

    public void inputData(Scanner sc) {
        System.out.print("Enter Roll Number: ");
        this.rollNumber = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        this.studentName = sc.nextLine();
        System.out.print("Enter CGPA: ");
        this.cgpa = sc.nextDouble();
        System.out.print("Enter Aptitude Score: ");
        this.aptitudeScore = sc.nextInt();
    }

    public void displayData() {
        System.out.printf("Roll No: %-5d | Name: %-15s | CGPA: %-5.2f | Aptitude: %-3d | Eligible: %s%n",
                rollNumber, studentName, cgpa, aptitudeScore, (checkEligibility() ? "Yes" : "No"));
    }

    public boolean checkEligibility() {
        return this.cgpa >= MIN_CGPA;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.rollNumber, other.rollNumber);
    }
}

class Placement {
    public int linearSearch(Student[] students, int targetRoll) {
        for (int i = 0; i < students.length; i++) {
            if (students[i].getRollNumber() == targetRoll) {
                return i;
            }
        }
        return -1;
    }

    public int binarySearch(Student[] students, int targetRoll) {
        int low = 0;
        int high = students.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midRoll = students[mid].getRollNumber();

            if (midRoll == targetRoll) {
                return mid;
            } else if (midRoll < targetRoll) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public int countEligible(Student[] students, int index) {
        if (index >= students.length) {
            return 0;
        }
        int current = students[index].checkEligibility() ? 1 : 0;
        return current + countEligible(students, index + 1);
    }

    private double sumCGPA(Student[] students, int index) {
        if (index >= students.length) {
            return 0.0;
        }
        return students[index].getCgpa() + sumCGPA(students, index + 1);
    }

    public double calculateAverageCGPA(Student[] students) {
        if (students.length == 0) {
            return 0.0;
        }
        return sumCGPA(students, 0) / students.length;
    }

    public Student findHighestCGPA(Student[] students, int index) {
        if (students.length == 0 || index >= students.length) {
            return null;
        }
        if (index == students.length - 1) {
            return students[index];
        }
        Student bestOfRest = findHighestCGPA(students, index + 1);
        return (students[index].getCgpa() >= bestOfRest.getCgpa()) ? students[index] : bestOfRest;
    }
}

public class PlacementTracker {
    private static void printAll(Student[] students) {
        for (Student s : students) {
            s.displayData();
        }
    }

    public static void main(String[] args) {
        Placement placementCell = new Placement();

        Student[] students = new Student[5];
        students[0] = new Student(104, "Aarav Sharma", 8.4, 88);
        students[1] = new Student(101, "Diya Patel", 7.2, 76);
        students[2] = new Student(105, "Rohan Verma", 9.1, 94);
        students[3] = new Student(102, "Sneha Reddy", 7.8, 82);
        students[4] = new Student(103, "Vikram Nair", 6.9, 70);

        System.out.println("=== ALL STUDENT RECORDS (UNSORTED) ===");
        printAll(students);

        int searchRoll1 = 105;
        System.out.println("\n--- Linear Search for Roll No " + searchRoll1 + " ---");
        int linIndex = placementCell.linearSearch(students, searchRoll1);
        if (linIndex != -1) {
            System.out.print("Found at index " + linIndex + ": ");
            students[linIndex].displayData();
        } else {
            System.out.println("Student not found.");
        }

        Arrays.sort(students);
        System.out.println("\n=== STUDENT RECORDS SORTED BY ROLL NUMBER ===");
        printAll(students);

        int searchRoll2 = 102;
        System.out.println("\n--- Binary Search for Roll No " + searchRoll2 + " ---");
        int binIndex = placementCell.binarySearch(students, searchRoll2);
        if (binIndex != -1) {
            System.out.print("Found at sorted index " + binIndex + ": ");
            students[binIndex].displayData();
        } else {
            System.out.println("Student not found.");
        }

        int eligibleCount = placementCell.countEligible(students, 0);
        System.out.println("\n--- Eligibility Count ---");
        System.out.println("Eligible Students (CGPA >= " + Student.MIN_CGPA + "): " + eligibleCount
                + " out of " + students.length);

        double avgCgpa = placementCell.calculateAverageCGPA(students);
        System.out.println("\n--- Average CGPA ---");
        System.out.printf("Average CGPA: %.2f%n", avgCgpa);

        Student topStudent = placementCell.findHighestCGPA(students, 0);
        System.out.println("\n--- Highest CGPA ---");
        if (topStudent != null) {
            System.out.print("Top Performer: ");
            topStudent.displayData();
        } else {
            System.out.println("No students available.");
        }
    }
}
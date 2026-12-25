import java.util.Scanner;

public class PlacementTracker
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int N = 5;
        Student[] A = new Student[N];

        System.out.print("Enter 1 to type student details, or 2 to use sample data: ");
        int choice = sc.nextInt();
        if (choice == 1)
        {
            for (int i = 0; i < N; i++)
            {
                System.out.println("\nStudent " + (i + 1));
                A[i] = new Student();
                A[i].inputData(sc);
            }
        }
        else
        {
            A[0] = new Student(104, "Aarav Sharma", 8.4, 88);
            A[1] = new Student(101, "Diya Patel", 7.2, 76);
            A[2] = new Student(105, "Rohan Verma", 9.1, 94);
            A[3] = new Student(102, "Sneha Reddy", 7.8, 82);
            A[4] = new Student(103, "Vikram Nair", 6.9, 70);
        }

        System.out.println("=== ALL STUDENT RECORDS (UNSORTED) ===");
        print(A);

        System.out.print("\nEnter Roll Number for Linear Search: ");
        int key = sc.nextInt();
        System.out.println("\n--- Linear Search for Roll No " + key + " ---");
        int pos = Placement.linearSearch(A, key);
        if (pos != -1)
        {
            System.out.print("Found at index " + pos + ": ");
            A[pos].displayData();
        }
        else
            System.out.println("Student not found.");

        MergeSort.mergeSort(A, 0, A.length - 1);
        System.out.println("\n=== STUDENT RECORDS SORTED BY ROLL NUMBER ===");
        print(A);

        System.out.print("\nEnter Roll Number for Binary Search: ");
        key = sc.nextInt();
        System.out.println("\n--- Binary Search for Roll No " + key + " ---");
        pos = Placement.binarySearch(A, key);
        if (pos != -1)
        {
            System.out.print("Found at sorted index " + pos + ": ");
            A[pos].displayData();
        }
        else
            System.out.println("Student not found.");

        System.out.println("\n--- Eligibility Count ---");
        System.out.println("Eligible Students (CGPA >= 7.5): " + Placement.countEligible(A, 0)
                + " out of " + N);

        System.out.println("\n--- Average CGPA ---");
        System.out.printf("Average CGPA: %.2f%n", Placement.calculateAverageCGPA(A));

        System.out.println("\n--- Highest CGPA ---");
        System.out.print("Top Performer: ");
        Placement.findHighestCGPA(A, 0).displayData();
    }

    static void print(Student[] A)
    {
        for (Student x : A)
            x.displayData();
    }
}

import java.util.Scanner;

public class Student
{
    private int rollNumber;
    private String studentName;
    private double cgpa;
    private int aptitudeScore;

    public Student()
    {
        rollNumber = 0;
        studentName = "Unknown";
        cgpa = 0.0;
        aptitudeScore = 0;
    }

    public Student(int r, String n, double c, int a)
    {
        rollNumber = r;
        studentName = n;
        cgpa = c;
        aptitudeScore = a;
    }

    public int getRollNumber()
    {
        return rollNumber;
    }

    public double getCgpa()
    {
        return cgpa;
    }

    public void inputData(Scanner sc)
    {
        System.out.print("Enter Roll Number: ");
        rollNumber = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        studentName = sc.nextLine();
        System.out.print("Enter CGPA: ");
        cgpa = sc.nextDouble();
        System.out.print("Enter Aptitude Score: ");
        aptitudeScore = sc.nextInt();
    }

    public void displayData()
    {
        String eligible = "No";
        if (checkEligibility())
            eligible = "Yes";
        System.out.printf("Roll No: %-5d | Name: %-15s | CGPA: %-5.2f | Aptitude: %-3d | Eligible: %s%n",
                rollNumber, studentName, cgpa, aptitudeScore, eligible);
    }

    public boolean checkEligibility()
    {
        return cgpa >= 7.5;
    }
}
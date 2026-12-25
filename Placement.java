public class Placement
{
    // Time O(n), Space O(1)
    static int linearSearch(Student[] A, int key)
    {
        for (int i = 0; i < A.length; i++)
        {
            if (A[i].getRollNumber() == key)
                return i;
        }
        return -1;
    }

    // Time O(log n), Space O(1). A must be sorted
    static int binarySearch(Student[] A, int key)
    {
        int L1 = 0;
        int R1 = A.length - 1;
        while (L1 <= R1)
        {
            int M1 = (L1 + R1) / 2;
            if (A[M1].getRollNumber() == key)
                return M1;
            else if (A[M1].getRollNumber() < key)
                L1 = M1 + 1;
            else
                R1 = M1 - 1;
        }
        return -1;
    }

    // Time O(n), Space O(n)
    static int countEligible(Student[] A, int i)
    {
        if (i == A.length)
            return 0;
        if (A[i].checkEligibility())
            return 1 + countEligible(A, i + 1);
        else
            return countEligible(A, i + 1);
    }

    // Time O(n), Space O(n)
    static double sumCGPA(Student[] A, int i)
    {
        if (i == A.length)
            return 0;
        return A[i].getCgpa() + sumCGPA(A, i + 1);
    }

    static double calculateAverageCGPA(Student[] A)
    {
        return sumCGPA(A, 0) / A.length;
    }

    // Time O(n), Space O(n)
    static Student findHighestCGPA(Student[] A, int i)
    {
        if (i == A.length - 1)
            return A[i];
        Student best = findHighestCGPA(A, i + 1);
        if (A[i].getCgpa() >= best.getCgpa())
            return A[i];
        else
            return best;
    }
}
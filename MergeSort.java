public class MergeSort
{
    // Time O(n log n), Space O(n)
    static void mergeSort(Student[] A, int L1, int R1)
    {
        if (L1 < R1)
        {
            int M1 = (L1 + R1) / 2;
            mergeSort(A, L1, M1);
            mergeSort(A, M1 + 1, R1);
            Copy_Sort_Combine(A, L1, R1, M1);
        }
    }

    static void Copy_Sort_Combine(Student[] A, int L1, int R1, int M1)
    {
        Student[] LA = new Student[M1 + 1 - L1];
        Student[] RA = new Student[R1 - M1];
        int i, j, k;
        for (i = 0; i < LA.length; i++)
            LA[i] = A[L1 + i];
        for (j = 0; j < RA.length; j++)
            RA[j] = A[M1 + j + 1];
        i = 0; j = 0; k = L1;
        while (i < LA.length && j < RA.length)
        {
            if (LA[i].getRollNumber() < RA[j].getRollNumber())
                A[k++] = LA[i++];
            else
                A[k++] = RA[j++];
        }
        while (i < LA.length)
            A[k++] = LA[i++];
        while (j < RA.length)
            A[k++] = RA[j++];
    }
}
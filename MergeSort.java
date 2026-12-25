public class MergeSort
{
    
    static void mergeSort(Student[] A, int LI, int RI)
    {
        if (LI < RI)
        {
            int MI = (LI + RI) / 2;
            mergeSort(A, LI, MI);
            mergeSort(A, MI + 1, RI);
            Copy_Sort_Combine(A, LI, RI, MI);
        }
    }

    static void Copy_Sort_Combine(Student[] A, int LI, int RI, int MI)
    {
        Student[] LA = new Student[MI + 1 - LI];
        Student[] RA = new Student[RI - MI];
        int i, j, k;
        for (i = 0; i < LA.length; i++)
            LA[i] = A[LI + i];
        for (j = 0; j < RA.length; j++)
            RA[j] = A[MI + j + 1];
        i = 0; j = 0; k = LI;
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
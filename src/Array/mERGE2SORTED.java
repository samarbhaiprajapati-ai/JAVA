package Array;

public class mERGE2SORTED {
    static void Merge(int[] a, int[] b,int[] c)
    {
        int i = 0,j = 0,k = 0;
        while(i <= a.length - 1 && j <= b.length - 1)
        {
            if(a[i] >= b[j])
            {
                c[k] = b[j];
                j++;
                k++;

            }
            else
            {
                c[k] = a[i];
                k++;
                i++;
            }
        }
        while (i <= a.length - 1)
        {
            c[k] = a[i];
            k++;
            i++;
        }
        while (j <= b.length - 1)
        {
            c[k] = b[j];
            k++;
            j++;
        }




    }

    static void main(String[] args) {
        int[] a = {0,0,3,9,10};
        int[] b = {1,4,6,9,11};
        int[] c = new int[10];
        Merge(a,b,c);
        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }
    }

}

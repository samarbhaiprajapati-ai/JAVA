package Array;

public class merge3 {

    static void main(String[] args) {
        int[] a = {0,0,3};
        int[] b = {1,4,6};
        int[] c = {2,5,7};
        int[] d = new int[9];
        merge3ele(a,b,c,d);
        for (int i = 0; i < d.length; i++) {
            System.out.print(d[i] + " ");
        }
    }
    static void merge3ele(int[] a,int[] b,int[] c,int[] d)
    {
        int i=0,j=0,k=0,l = 0,min = -1;
        while(i <= a.length-1 && j <= b.length - 1 && k <= c.length - 1)
        {
            min = Math.min(a[i],Math.min(b[j],c[k]));
            if(min == a[i])
            {
                d[l] = a[i];
                i++;
            }
            else if(min == b[j])
            {
                d[l] = b[j];
                j++;
            }
            else
            {
                d[l] = c[k];
                k++;

            }
            l++;
        }
        if(i == a.length)
        {

            while(j <= b.length - 1 && k <= c.length - 1)
            {
                if(b[j] >= c[k])
                {
                    d[l] = c[k];
                    k++;
                    l++;

                }
                else
                {
                    d[l] = b[j];
                    l++;
                    j++;
                }
            }
            while (j <= b.length - 1)
            {
                d[l] = b[j];
                l++;
                j++;
            }
            while (k <= c.length - 1)
            {
                d[l] = c[k];
                k++;
                l++;
            }




        }
        if(j == b.length)
        {

            while(i <= a.length - 1 && k <= c.length - 1)
            {
                if(a[i] >= c[k])
                {
                    d[l] = c[k];
                    k++;
                    l++;

                }
                else
                {
                    d[l] = a[i];
                    l++;
                    i++;
                }
            }
            while (i <= a.length - 1)
            {
                d[l] = a[i];
                i++;
                l++;
            }
            while (k <= c.length - 1)
            {
                d[l] = c[k];
                k++;
                l++;
            }




        }
        if(k == c.length)
        {

            while(i <= a.length - 1 && j <= b.length - 1)
            {
                if(a[i] >= b[j])
                {
                    d[l] = b[j];
                    j++;
                    l++;

                }
                else
                {
                    d[l] = a[i];
                    l++;
                    i++;
                }
            }
            while (i <= a.length - 1)
            {
                d[l] = a[i];
                i++;
                l++;
            }
            while (j <= b.length - 1)
            {
                d[l] = b[j];
                j++;
                l++;
            }




        }
    }
}

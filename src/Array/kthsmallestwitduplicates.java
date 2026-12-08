package Array;

import java.util.Arrays;

public class kthsmallestwitduplicates {
    public int kthSmallest(int[] arr, int k) {
        Arrays.sort(arr);
        int i = 1,j = 1;
        int a = arr[0];

        while(i < arr.length)
        {
            if(j== k)
            {
                if(a != arr[i])
                {

                    a = arr[i];
                }
                j++;
            }
            i++;
        }
        return a;
    }
}

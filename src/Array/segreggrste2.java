package Array;

public class segreggrste2 {
    void segregate0and1(int[] arr) {
        int n = arr.length,idx = 0;
        int end = n - 1,t = -1;
        while(idx < end)
        {

            if(arr[idx] == 0) idx++;
            if(arr[end] == 1) end--;
            if(arr[idx] == 1 && arr[end] == 0 && idx < end)
            {
                t = arr[idx];
                arr[idx] = arr[end];
                arr[end] = t;
                idx++;
                end--;
            }


        }
    }
}

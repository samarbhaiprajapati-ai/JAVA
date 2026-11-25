package Array;

public class segrgrate {
    void segregate0and1(int[] arr) {
        int n = arr.length;
        int zero = 0;
        int one = 0,i = 0;
        for(int ele : arr)
        {
            if(ele == 0)zero++;
            else one++;
        }
        while(i < zero)
        {
            arr[i] = 0;
            i++;
        }
        while(i <= n - 1)
        {
            arr[i] = 1;
            i++;
        }

        return;
    }
}

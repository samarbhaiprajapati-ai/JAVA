package Array;

public class missinginarray {
    long SUMOFARRAY(int arr[])
    {
        long sum = 0;
        int n = arr.length;
        for (int i = 0; i < n ; i++)
        {
            sum = sum + arr[i];
        }
        return sum;
    }
    int missingNum(int arr[]) {
        long n = arr.length+ 1;
        long ac = (n * (n  + 1)) / 2;
        return (int)(ac - SUMOFARRAY(arr));


    }
}

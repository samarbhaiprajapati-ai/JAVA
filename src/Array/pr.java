package Array;

public class pr {
    static void reverse(int[] arr,int s,int e)
    {
        int n = arr.length;
        int i = s,t =  -1;
        int j = e;
        while(i < j)
        {
            t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
            j--;
            i++;

        }
    }
    static void rotate(int[] arr,int d,int end)
    {
        int n = arr.length;
        d %= n;
        reverse(arr,d,end);
        reverse(arr,0,d - 1);
        reverse(arr,0,end);

    }
    static void main()
    {
        int[] arr = {1,2,3,4,5,6};
        rotate(arr,2,4);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
    }

}

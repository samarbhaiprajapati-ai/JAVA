package Array;

public class rotate2 {
    public static void reverseArray(int[] arr,int start,int end) {
        // code here
        int temp =  -1;
        for(int i =  0;i < arr.length - 1;i++)
        {
            if(start > end) break;
            temp =  arr[start];
            arr[start] =  arr[end];
            arr[end] =  temp;
            start++;
            end--;
        }

    }
    public static void rotate(int[]arr,int d)
    {
        int n = arr.length;
                reverseArray(arr,0,n - 1);
                reverseArray(arr,0,n-d - 1);
                reverseArray(arr,n - d,n - 1);
        for (int i = 0; i < arr.length ; i++) {
            System.out.println(arr[i]);
        }
    }

    static void main(String[] args) {
        int[] a = {1,2,3,4,5};
                rotate(a,3);
    }

}

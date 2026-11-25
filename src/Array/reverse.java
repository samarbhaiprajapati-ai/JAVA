package Array;

public class reverse {
    public static void reverseArray(int[] arr) {
        // code here
        int start =  0,end =  arr.length - 1,temp =  -1;
        for(int i =  0;i < arr.length - 1;i++)
        {
            if(start > end) break;
            temp =  arr[start];
            arr[start] =  arr[end];
            arr[end] =  temp;
            start++;
            end--;
        }
        for (int i = 0; i < arr.length ; i++) {
            System.out.println(arr[i]);
        }
    }
    public static void main()
    {
        int[] a = {1,2,3,4};
        reverseArray(a);
//        for (int i = 0; i < a.length - 1; i++) {
//            System.out.println(a[i]);
//        }
    }
}

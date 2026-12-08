package Array;

public class kthsmallest {
    public static int kthSmallest(int[] arr, int k) {
        int minidx = -1,t = -2;
        for (int i = 0; i < k; i++) {
            minidx = i;
            for (int j = i; j < arr.length; j++) {
                if(arr[j] < arr[minidx])minidx = j;
            }
            t = arr[i];
            arr[i] = arr[minidx];
            arr[minidx] = t;
        }
        return arr[k -1];
    }
    static void main(String[] args) {
        int[] arr  = {7,6,5,4,332,1};

        System.out.println(kthSmallest(arr,3));



        }
}
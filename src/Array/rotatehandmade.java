package Array;

public class rotatehandmade {
    public static void rotateArr(int arr[], int d) {

        for (int j = 1; j <= d ; j++) {
            int n = arr.length,a= arr[0];
            for (int i = 1; i < n; i++) {
                arr[i - 1] = arr[i];
            }
            arr[n - 1] = a;
        }

    }

    static void main(String[] args) {
        int[] arr = {7,3,9,1};
        rotateArr(arr,9);
        for(int ele: arr)
        {
            System.out.println(ele);
        }
    }
}

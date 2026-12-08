package Sorting;

public class selectionDesc {
    static void Selection_Sort(int[] arr)
    {
        int n = arr.length,t = -1;
        int Maxidx = Integer.MAX_VALUE;
        for (int i = 0; i < n - 1; i++) {
            Maxidx = i;
            for (int j = i; j < n; j++) {

                if(arr[j] > arr[Maxidx])Maxidx = j;
            }
            t = arr[i];
            arr[i] = arr[Maxidx];
            arr[Maxidx] = t;
        }
    }
    static void main(String[] args) {
        int[] arr  = {4, 47,0,-3,5,24};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        Selection_Sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

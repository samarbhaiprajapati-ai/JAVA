package Sorting;

public class BubbleSortInDesc {
    static void Desc(int[] arr)
    {
        int n = arr.length,t = -1;
        for (int j = 0; j < n - 1; j++) {
            boolean IsSort = true;
            for (int i = 0; i < n - 1- j; i++) {
                if(arr[i] < arr[i + 1])
                {
                    t = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = t;
                    IsSort = false;
                }
                if(IsSort == true) return;
            }
        }

    }

    static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        Desc(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}

package Sorting;

public class BubbleSortBasic {
    static void BubbleSort(int[] arr)
    {
        int t  = -1;
        for (int j = 0; j < arr.length -1; j++) {
            for(int i = 0;i < arr.length - 1-j;i++)
            {
                boolean IsSort = true;
                if(arr[i] > arr[i + 1])
                {
                    t = arr[i];
                    arr[i] = arr[i + 1 ];
                    arr[i + 1] = t;
                    IsSort = false;
                }
                if(IsSort == true) return;
            }
        }

        return;

    }

    static void main(String[] args) {
        int[] arr  = {7,6,5,4,3,2,1};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        BubbleSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

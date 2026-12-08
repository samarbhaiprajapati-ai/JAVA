package Sorting;

import java.util.Arrays;

public class SelectionSort {

    static void Selection_Sort(int[] arr)
    {
        int min = 0,t = -1;
        for (int i = 0; i < arr.length ; i++) {
            for (int j = i; j < arr.length; j++) {
                if(arr[j] < arr[min]) min = j;
            }
            t = arr[i];
            arr[i] = arr[min];
            arr[min] = t;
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

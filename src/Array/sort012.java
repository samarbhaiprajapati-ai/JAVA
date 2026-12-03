package Array;

public class sort012 {

    public static void Sort012(int[] arr) {
        // code here
        int zero  = 0,One  = 0,Two  = 0;
        for(int i  = 0;i < arr.length;i++)
        {
            if(arr[i] == 0) zero++;
            else if(arr[i] == 1) One++;
            else Two++;
        }
        int i = 0;
        while(i < zero)
        {
            arr[i] = 0;
            i++;
        }
        while(i < One+ zero)
        {
            arr[i] = 1;
            i++;
        }
        while(i < One + Two + zero)
        {
            arr[i] = 2;
            i++;
        }
    }
    public  static void main(){
        int[] arr = {0, 1, 2, 0, 1, 2};
        Sort012(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

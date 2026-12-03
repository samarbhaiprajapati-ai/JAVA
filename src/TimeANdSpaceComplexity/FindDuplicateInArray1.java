package TimeANdSpaceComplexity;

public class FindDuplicateInArray1 {

    static int Duplicate(int[] arr)
    {

        int n = arr.length,ele = -1;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
               if(arr[i] == arr[j])
               {
                   ele = arr[i];
                   break;
               }




            }

        }
        return ele;
    }

    static void main(String[] args) {
        int a[] ={1,2,3,3,4};
        System.out.println(Duplicate(a));
    }
}

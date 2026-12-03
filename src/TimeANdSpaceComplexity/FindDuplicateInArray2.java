package TimeANdSpaceComplexity;

public class FindDuplicateInArray2 {
    public static int Duplicate(int[] arr)
    {
        boolean[] flag = new boolean[arr.length + 1];
        for (int i = 0; i < arr.length; i++)
        {
            if(flag[arr[i]] == true)
                return arr[i];
            flag[arr[i]] = true;
        }
        return -1;
    }

    static void main(String[] args) {
        int a[] ={1,1,2,3,4};
        System.out.println(Duplicate(a));
    }
}

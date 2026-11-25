package loops;

public class foreachi {
    static void main(String[] args) {
        int[] arr = {3,5,7,5,3};

        for(int ele : arr)
        {
            ele *= 2;
            System.out.println(ele);

        }
//        for(int ele : arr)
//        {
//            System.out.println(ele);
//        }
    }
}

package arraylist;

import java.util.ArrayList;

public class Reverse {
    static void Reverse(ArrayList<Integer> Arr)
    {

        int i = 0,t = -1;
        int j = Arr.size() - 1;

        while(i < j)
        {
            t = Arr.get(i);
            Arr.set(i,Arr.get(j));
            Arr.set(j,t);
            j--;
            i++;

        }
    }


    static void main(String[] args) {
        ArrayList <Integer> a = new ArrayList<>();
        a.add(0);
        a.add(8);
        a.add(12);
        a.add(16);
        System.out.println(a);
        Reverse(a);
        System.out.println(a);
    }
}

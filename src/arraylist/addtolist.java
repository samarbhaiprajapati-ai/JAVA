package arraylist;

import java.util.ArrayList;

public class addtolist {
    static ArrayList <Integer> Sum(ArrayList <Integer> a,ArrayList <Integer> b)
    {
        ArrayList <Integer> c = new ArrayList<>();
        int n = Math.max(a.size(),b.size()) - 1;
        int i = a.size() - 1,j= b.size() - 1;
        if(n ==  a.size() - 1)
        {
         while(i != j)
         {
             b.add(0,0);
             i--;
         }
         while(i != -1)
         {
             c.add(i,a.get(i) + b.get(i));
             i--;
         }
        }
        else
        {
            while(i != j)
            {
                a.add(0,0);
                j--;
            }
            while(i != -1)
            {
                c.add(i,a.get(i) + b.get(i));
                i--;
            }
        }

        return c;
    }

    static void main(String[] args) {
        ArrayList <Integer> a = new ArrayList<>();
        ArrayList <Integer> b = new ArrayList<>();
        ArrayList <Integer> c = new ArrayList<>();
        a.add(1);
        a.add(2);
        b.add(1);
        b.add(2);
        b.add(3);
        c = Sum(a,b);
        System.out.println(c);

    }
}

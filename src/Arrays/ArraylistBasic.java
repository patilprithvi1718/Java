package Arrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ArraylistBasic {
    static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(25);
        arr.add(18);
        arr.add(5);
        arr.add(56);
        arr.add(34);

        System.out.println(arr.get(2));  //arr[2]
        arr.set(3,55);   // arr[3] = 55
        System.out.println(arr);

        int n = arr.size();   //arr.length

        //25 18 5 55 34
        arr.add(59);   //25 18 5 55 34 59
        System.out.println(arr);

        arr.add(2,06);
        System.out.println(arr);

        arr.remove(3);
        System.out.println(arr);

        Collections.reverse(arr);
        System.out.println(arr);
    }
}

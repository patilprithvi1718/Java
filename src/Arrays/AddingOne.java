package Arrays;

import java.util.ArrayList;

public class AddingOne {
    static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(9);
        arr.add(9);
        arr.add(9);
        arr.add(9);
        arr.add(9);
        int n = arr.size();
        int carry = 1;
        for (int i = n-1; i >= 0; i--) {
            if (arr.get(i) + carry <= 9){
            arr.set(i,arr.get(i)+carry);
            carry = 0;
            break;
            }
            else {
                arr.set(i,0);
                carry = 1;
            }
        }
        if(carry == 1){
            arr.add(0,1);

        }
        System.out.println(arr);
    }
}

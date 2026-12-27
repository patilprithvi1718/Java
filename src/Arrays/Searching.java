package Arrays;

import java.util.Scanner;

public class Searching {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int target = s.nextInt();
        int [] arr = {21,34,2,333,43,3,};
        boolean flag = false;   //target is not in array
        for(int i=0; i<arr.length; i++){
            if(arr[i] == target) {
                flag = true;  //target is in array
                break;
            }
        }
        if(flag == true) System.out.println("Target exists in Array.");
        else System.out.println("Target is not exist in Array.");
    }
}

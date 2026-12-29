package Arrays;

import java.util.Scanner;

public class RotateArrays {
    public static void Reverse(int [] arr,int i, int j){
       while(i<j){
           int temp = arr[i];
           arr[i] = arr[j];
           arr[j] = temp;
           i++;
           j--;
       }

    }
    static void main(String[] args) {
        int [] arr = {2,5,3,1,8,7,9,4};
        int n = arr.length;
        Scanner s = new Scanner(System.in);
        int d = s.nextInt();
        d %= n;
        Reverse(arr,0,d-1);
        Reverse(arr,d,n-1);
        Reverse(arr,0,n-1);
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }

}

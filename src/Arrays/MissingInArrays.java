package Arrays;

import java.util.Scanner;

public class MissingInArrays {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Size: ");
        int n = s.nextInt();
        int [] arr = new int[n-1];
        System.out.print("Enter Array Elements: ");
        for(int i=0; i<n-1; i++){
            arr[i] = s.nextInt();
        }
        int sum = n*(n+1) / 2;
        int arraysum = 0;
        for(int ele : arr){
            arraysum += ele;
        }
        int missing = sum - arraysum;
        System.out.print(missing+" ");
    }
}

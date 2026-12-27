package Arrays;

import java.util.Scanner;

public class SumOfArrays {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Size of Arrays: ");
        int n = s.nextInt();
        int arr[] =  new int[n];
        int sum = 0;
        System.out.print("Enter Elements of Arrays: ");
        for(int i=0; i<n; i++){
            arr[i] = s.nextInt();
            sum += arr[i];
        }
        System.out.print("Sum Of Array Elements is: "+sum);
    }
}

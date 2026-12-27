package Arrays;

import java.util.Scanner;

public class MinimumInArray {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Size: ");
        int n = s.nextInt();
        int arr[] = new int[n];
        int min = arr[0];
        for(int i=0; i<n; i++){
            arr[i] = s.nextInt();
        }
        for(int i=0; i<n; i++) {
            if (arr[i] < min) min = arr[i];

        }
        System.out.print("Minimum Element in Array: "+min);
    }
}

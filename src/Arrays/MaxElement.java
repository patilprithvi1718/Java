package Arrays;

import java.util.Scanner;

public class MaxElement {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Size: ");
        int n = s.nextInt();
        int arr[] = new int[n];
        int max = arr[0];
        for(int i=0; i<n; i++){
            arr[i] = s.nextInt();
        }
        for(int i=0; i<n; i++) {
            if (arr[i] > max) max = arr[i];

        }
        System.out.print("Maximum Element in Array: "+max);
    }
}

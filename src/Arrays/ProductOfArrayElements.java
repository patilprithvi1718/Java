package Arrays;

import java.util.Scanner;

public class ProductOfArrayElements {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Size Of An Array: ");
        int n = s.nextInt();
        int arr[] = new int[n];
        int prod = 1;

        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
            prod *= arr[i];

        }
        System.out.print("Product Of Arrays: "+prod);
    }

}

package Arrays;

import java.util.Scanner;

public class NegativeElements {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int n = s.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter Array Elements: ");
        for(int i=0; i<n; i++) {
            arr[i] = s.nextInt();
        }
        System.out.print("Negative Elements of Array: ");
            for(int i=0; i<n; i++){
             if(arr[i]<0)   System.out.print(arr[i]+" ");

            }
        }
    }


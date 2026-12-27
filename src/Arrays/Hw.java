package Arrays;

import java.util.Scanner;

public class Hw {
    static void main(String[] args) {
        int mul = 1;
        int sum = 0;
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int [] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = s.nextInt();
        }

        for(int i=0; i<n; i++){
            if(i%2==0)
            System.out.print(2*arr[i]+" ");
            else System.out.print((10+arr[i])+" ");
        }
    }
}

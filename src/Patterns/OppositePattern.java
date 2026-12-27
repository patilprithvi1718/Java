package Patterns;

import java.util.Scanner;

public class OppositePattern {
    static void main() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = s.nextInt();
        for(int i=1; i<=n; i++) {
            for (int j = 1; j <= n+1-i; j++) {
                System.out.print((char)(j+96)+" ");
            }
            System.out.println();
        }


    }
}



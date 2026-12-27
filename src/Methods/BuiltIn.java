package Methods;

import java.util.Scanner;

public class BuiltIn {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Numbers: ");
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        int d  = s.nextInt();
        System.out.println(Math.max(Math.max(a,b),Math.max(c,d)));
    }
}

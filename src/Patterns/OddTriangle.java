package Patterns;
import java.util.*;
public class OddTriangle {
    static void main() {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int a=1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(a+" ");
                a += 2;
            }
            System.out.println();
        }
    }
}

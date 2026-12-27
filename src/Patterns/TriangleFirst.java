package Patterns;
import java.util.*;
public class TriangleFirst {
    static void main() {
       Scanner s = new Scanner(System.in);
        System.out.print("Enter Number:");
        int n = s.nextInt();
        for(int i=1; i<=n; i++) {
            for (int j = 1; j <= i; j++) {
                if(i%2==0) {
                    System.out.print((char) (j + 64) + " ");
                }
                else System.out.print(j+" ");
            }
            System.out.println();
        }

            }
    }


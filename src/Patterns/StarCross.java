package Patterns;
import java.util.*;
public class StarCross {
    static void main() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = s.nextInt();
        for(int i=1; i<=n; i++)
        {
            for(int j=1; j<=n; j++)
            {
                if(i==j || i+j==n+1) {
                    System.out.print("*");
                }
                    else System.out.print(" ");
                }
            System.out.println();
            }
        }
    }

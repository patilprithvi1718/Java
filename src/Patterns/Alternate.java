package Patterns;
import java.util.*;
public class Alternate {
    static void main() {
      Scanner s = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = s.nextInt();
        for(int i=1; i<=n; i++)
        {
            for(int j=1; j<=n; j++){
                if(i%2==0) {
                    System.out.print((char) (i + 64) + " ");
                }
                else{
                    System.out.print((char)(i+96)+" ");
                }
            }
            System.out.println();
        }
    }
}

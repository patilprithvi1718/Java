package While_Loops;
import java.util.*;
public class Sumrev {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = s.nextInt();
        int r=0;
        int original = n;
        while (n != 0){
            r *= 10;
            r += (n%10);
            n /=10;

        }
        System.out.println("Reverse of n is : "+r);
        System.out.print("Sum of Numbers: "+(original+r));
    }
}

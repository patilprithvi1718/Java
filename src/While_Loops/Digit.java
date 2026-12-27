package While_Loops;
import java.util.*;
public class Digit {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = s.nextInt();
        if(n==0) n = 7;
        int count = 0;
        while(n!=0)
        {
            n /= 10;
            count++;
        }
        System.out.println("Number has "+count+" Digits");
    }
}

package While_Loops;
import java.util.*;
public class Reverse {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = s.nextInt();
        int r=0;
        while (n != 0){
             r *= 10;
             r += (n%10);
             n /=10;
        }
        System.out.println(r);

    }
}

package For_Loops;
import java.util.*;
public class Factorial {
    static void main() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = s.nextInt();

        int a = 1;
        for(int i =1 ; i<=n; i++)
        {
            a *= i;
            System.out.println(a);
        }


    }
}

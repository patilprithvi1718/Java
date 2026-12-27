package For_Loops;
import java.util.*;
public class Power {
    static void main() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Base: ");
        int a = s.nextInt();

        System.out.print("Enter raise: ");
        int b = s.nextInt();
        int n = 1;

        for(int i =1; i<=b; i++)
        {
            n *= a;
        }
        System.out.println(n);
    }
}

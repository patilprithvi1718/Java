package For_Loops;
import java.util.*;
public class Ap {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = s.nextInt();
        int a=2;
        int d=3;
        for(int i=1; i<=n; i++) {
            System.out.print(a + " ");
            a += d;
        }
    }
}

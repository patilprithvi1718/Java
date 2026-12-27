package For_Loops;
import java.util.Scanner;
public class GP {
    public static void main(String[] args) {
        int a = 1;
        int r = 2;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n=s.nextInt();
        for(int i=1; i<=n; i++) {
            System.out.println(a);
            a *= r;
        }
    }
}

package For_Loops;
import java.util.*;
public class HW {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = s.nextInt();

        for(int i=1; i<=n; i++) {

            System.out.println(i);
            System.out.println(n-1);
            n--;

        }



        }
    }


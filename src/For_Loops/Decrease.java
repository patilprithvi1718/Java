package For_Loops;
import java.util.*;

public class Decrease {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = s.nextInt();
        int i;
        for(i=n; i>=1; i--)
            System.out.println(i);
    }
}

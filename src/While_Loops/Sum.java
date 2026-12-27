package While_Loops;
import java.util.*;
public class Sum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = s.nextInt();
        if(n<0)
            n = -n;
        int sum=0;
        while(n != 0)
        {
            sum += n%10;
            n /= 10;
        }
        System.out.println(sum);
    }
}

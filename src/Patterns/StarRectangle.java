package Patterns;
import java.util.*;
public class StarRectangle {
    static void main() {

        System.out.print("Enter Columns: ");
        Scanner s = new Scanner(System.in);
        int col = s.nextInt();
        System.out.print("Enter Rows: ");
        int row = s.nextInt();
        for(int i =1; i<=row; i++) {
            for (int j = 1; j <= col; j++) {
                System.out.print("* ");

            }
            System.out.println();
        }
    }
}
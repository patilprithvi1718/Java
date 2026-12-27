package Patterns;
import java.util.*;
public class HollowRectangle {
    static void main() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Rows: ");
        int row = s.nextInt();
        System.out.print("Enter Columns: ");
        int col = s.nextInt();
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= col; j++) {
                if (i == 1 || i == row || j == 1 || j == col)
                    System.out.print("* ");
                else System.out.print("# ");


            }
            System.out.println();
        }
    }
}
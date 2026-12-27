package For_Loops;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = s.nextInt();
        boolean flag = true;
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n%i == 0){
                flag = false;
                break;
            }
        }
        if (n == 1) System.out.println("Neither Prime nor Composite");
        else if(flag==false) System.out.println("Composite Number");
        else System.out.println("Prime Number");

    }
}

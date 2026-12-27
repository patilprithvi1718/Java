package Arrays;

public class PassingArraysToFunctions {
    static void main(String[] args) {
        int [] x= {10,20,30,40,50};
        change(x);
        System.out.println(x[4]);
    }
    public static void change(int [] y){
        y[4] = 20;
    }
}

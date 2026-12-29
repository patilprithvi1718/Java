package Arrays;

public class Segregate {
    public static void segregate(int[] arr) {
        int no0 = 0;
        int no1 = 0;
        for (int ele : arr) {
            if (ele == 0) no0++;
            else no1++;
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (i < no0) ? 0 : 1;
        }
    }


    public static void main(String[] args) {
        int[] arr = {0, 0, 1, 1, 0, 1, 0,};
        segregate(arr);
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
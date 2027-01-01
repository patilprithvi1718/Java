package Arrays;

public class WaveArray {
    public static void Convert (int [] arr){
        int i=0;
        int j=1;
        int n = arr.length;
        while (j < n) {
            int temp = arr[i];
          arr [i] = arr[j];
            arr[j] = temp;
            i+=2;
            j+=2;

        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }

    }
    static void main(String[] args) {
        int [] arr = {2,4,6,8,9,15,40};
        Convert(arr);

    }
}

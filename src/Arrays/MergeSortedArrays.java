package Arrays;

public class MergeSortedArrays {
    public static void merge(int[] c, int[]b, int[]a){
        int i=0, j=0, k=0;
        while(i<a.length && j<b.length){
            if(a[i]<b[j]){
                c[k] = a[i];
                i++;
                k++;
            }
            else{
                c[k] = b[j];
                j++;
                k++;
            }

        }
        if(i==a.length) {   //a array over
            while (j < b.length) {
                c[k] = b[j];
                j++;
                k++;
            }
        }
            else {                //b array over
                while(i<a.length){
                    c[k] = a[i];
                    i++;
                    k++;
            }

        }
    }
    static void main(String[] args) {
        int[] a = {2,5,6,9,20};
        int [] b = {1,3,4,5,7,8};

        int[] c = new int[a.length + b.length];
        for(int ele:c) System.out.print(ele+" ");
        System.out.println();
        merge(c,b,a);
        for(int ele:c) System.out.print(ele+" ");
        System.out.println();
    }
}

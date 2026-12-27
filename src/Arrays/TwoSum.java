package Arrays;

public class TwoSum {
    static void main(String[] args) {
        int [] arr = {2,27,-1,3,22};
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i] + arr[j] == 2)
                    System.out.println(arr[i]+" "+arr[j]);
            }
        }
    }
}

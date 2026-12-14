package array;
import java.util.*;
public class RotateArrayByOne {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = in.nextInt();

        }

        int temp = arr[0];
        for (int i=0; i<arr.length-1; i++){
            arr[i]=arr[i+1];
        }

        arr[arr.length-1]=temp;

        System.out.println(Arrays.toString(arr));


    }


}

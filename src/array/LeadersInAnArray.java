package array;

import java.util.Arrays;
import java.util.Scanner;

public class LeadersInAnArray {
    public int[] leaders(int[] nums) {
        int[] arr = new int[nums.length];
        int p=0;

        for (int i=0;i<nums.length;i++){
            int sts=0;
            for (int j=i+1;j<nums.length;j++){
                if (nums[j]>nums[i]){
                    sts=1;
                    break;
                }
            }
            if (sts==1){
                continue;
            }
            else{
                arr[p]=nums[i];
                p++;
            }

        }

        return Arrays.copyOf(arr,p);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int a = sc.nextInt();

        int[] nums1 = new int[a];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < a; i++) {
            nums1[i] = sc.nextInt();
        }


        LeadersInAnArray obj = new LeadersInAnArray();
        int[] result = obj.leaders(nums1);

        System.out.println(Arrays.toString(result));

        sc.close();
    }
}

package array;

import java.util.Arrays;
import java.util.Scanner;

public class UnionOfTwoSortedArrays {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int a = sc.nextInt();

        int[] nums1 = new int[a];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < a; i++) {
            nums1[i] = sc.nextInt();
        }


        System.out.print("Enter size of second array: ");
        int b = sc.nextInt();

        int[] nums2 = new int[b];

        System.out.println("Enter second array elements:");
        for (int i = 0; i < b; i++) {
            nums2[i] = sc.nextInt();
        }


        Solution obj = new Solution();
        int[] result = obj.unionArray(nums1, nums2);

        System.out.println("Union: " + Arrays.toString(result));

        sc.close();
    }
        


}

class Solution {
    public int[] unionArray(int[] nums1, int[] nums2) {
        int a = nums1.length;
        int b = nums2.length;
        int[] arr = new int[a+b];

        int i = 0;
        int j = 0;
        int p = 0;

        while(i<a && j<b){
            if (i!=0 && (nums1[i]==nums1[i-1])){
                i++;
                continue;

            }
            if (j!=0 && (nums2[j]==nums2[j-1])){
                j++;
                continue;
            }

            if (nums1[i]==nums2[j]){
                arr[p]=nums1[i];
                i++;
                j++;
                p++;
            }
            else if (nums1[i]<nums2[j]){
                arr[p]=nums1[i];
                i++;
                p++;
            }

            else {
                arr[p]=nums2[j];
                j++;
                p++;
            }
        }

        if (i!=a){
            for (int k = i; k < a; k++){


                if (k!=0 && nums1[k]==nums1[k-1]){
                    continue;
                }
                arr[p]=nums1[k];
                p++;
            }
        }
        else {
            for (int k = j; k < b; k++){

                if (k!=0 && nums2[k]==nums2[k-1]){
                    continue;
                }
                arr[p]=nums2[k];
                p++;
            }
        }
        return Arrays.copyOf(arr, p);
    }
}
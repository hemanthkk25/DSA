package array;

import java.util.Arrays;
import java.util.Scanner;

public class IntersectionOfTwoSortedArray {
    static class Solution {
        public int[] intersectionArray(int[] nums1, int[] nums2) {
            int i = 0, j = 0, p = 0;

            int a = nums1.length;
            int b = nums2.length;

            int[] arr = new int[a+b];

            while(i<a && j<b){
                if (nums1[i]==nums2[j]){
                    arr[p]=nums1[i];
                    p++;
                    i++;
                    j++;
                }

                else if (nums1[i]>nums2[j]){
                    j++;
                }

                else if (nums1[i]<nums2[j]){
                    i++;
                }
            }

            return Arrays.copyOf(arr,p);

        }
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


        System.out.print("Enter size of second array: ");
        int b = sc.nextInt();

        int[] nums2 = new int[b];

        System.out.println("Enter second array elements:");
        for (int i = 0; i < b; i++) {
            nums2[i] = sc.nextInt();
        }


        Solution obj = new Solution();
        int[] result = obj.intersectionArray(nums1, nums2);

        System.out.println("Union: " + Arrays.toString(result));

        sc.close();
    }
}

package org.example;

import java.util.Arrays;

public class TwoPointerTwoSum {
    public static boolean main() {
        int arr[] = {3,5,2,5,7,4,8,1};
        Arrays.sort(arr);
        int target = 12;
        int i = 0; int j = arr.length-1;
        while(i<j){
            if(arr[i]+arr[j]==target){
                return true;
            } else if (arr[i] + arr[j] < target) {
                i++;
            } else if(arr[i] + arr[j] > target){
                j--;

            }
        }
        return false;
    }
    public static void main(String[] args) {
        boolean result = main();
        if (result) {
            System.out.println("The two numbers exist in the array.");
        } else {
            System.out.println("The two numbers do not exist in the array.");

        }
    }
}

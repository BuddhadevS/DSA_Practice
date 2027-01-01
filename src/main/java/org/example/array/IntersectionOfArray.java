package org.example.array;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class IntersectionOfArray {
    public static void main(String[] args) {
        int arr[] ={4,5,2,5,8,2,3,1};
        int brr[]={1,5,3};
        //common eleement from both array then op is 1,3,5

        ArrayList<Integer> ans = new ArrayList<>();
        int i=0; int j =0;
        Arrays.sort(arr);
        Arrays.sort(brr);
        while(i<arr.length && j<brr.length){
            if(arr[i]==brr[j]){
                if(ans.isEmpty() || ans.get(ans.size()-1) !=arr[i]){
                    ans.add(arr[i]);
                }
                i++;
                j++;
            }
            else if(arr[i]<brr[j]){
                i++;
            }
            else if(arr[i]>brr[j]){
                j++;
            }
        }
        System.out.print(ans+" ");

    }
}

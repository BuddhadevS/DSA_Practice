package org.example.java;

import java.util.ArrayList;
import java.util.Arrays;

public class CommonElementFromTwoArray {
    public static void main(String[] args) {
        int arr[] = {5,4,3,2,1};
        int brr[] = {2,3,3,3,5};
        Arrays.sort(arr);
        Arrays.sort(brr);
        ArrayList<Integer> a = new ArrayList<>();

        int i=0;
        int j=0;
        while(i<arr.length && j<brr.length){
            if(arr[i]==brr[j]){
                a.add(arr[i]);
                i++;
                j++;
            }
            else if(arr[i]<arr[j]){
                i++;
            }
            else{
                j++;
            }

        }
        for(int b: a){
            System.out.print(b+" ");
        }
    }
}

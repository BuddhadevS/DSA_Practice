package org.example.array;

import java.util.ArrayList;
import java.util.Arrays;

public class Practice {
    public static void main(String[] args) {
        int arr[] ={2,3,4,5,4,2,5,1};
        int brr[] ={2,3,1,6};
        Arrays.sort(arr);
        Arrays.sort(brr);
        ArrayList<Integer> ans = new ArrayList<>();
        int i=0; int j=0;
        while(i<arr.length && j<brr.length){
            if(arr[i]==brr[j]){
                if(ans.isEmpty() || ans.get(ans.size()-1) !=arr[i]){
                    ans.add(arr[i]);
                }
                i++;
                j++;
            } else if (arr[i]<brr[j]) {
                if(ans.isEmpty() || ans.get(ans.size()-1) !=arr[i]){
                    ans.add(arr[i]);

                }
                i++;
            }
            else if(arr[i]>brr[j]){
                if(ans.isEmpty() || ans.get(ans.size()-1)!=brr[j]){
                    ans.add(brr[j]);


                }
                j++;
            }
        }

        while(i<arr.length){
            if(ans.isEmpty() || ans.get(ans.size()-1)!=arr[i]){
                ans.add(arr[i]);


            }
            i++;
        }
        while(j<brr.length){
            if(ans.isEmpty() || ans.get(ans.size()-1)!=brr[j]){
                ans.add(brr[j]);


            }
            j++;
        }
        System.out.print(ans);


    }
}

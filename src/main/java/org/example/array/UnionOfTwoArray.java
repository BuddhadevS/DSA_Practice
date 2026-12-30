package org.example.array;

import java.util.ArrayList;
import java.util.Arrays;

public class UnionOfTwoArray {
    public static void main(String[] args) {
        int arr[] = {5,6,3,2,1,4,5,6};
        int brr[] = {2,3};

        //{1,2,3,4,5,6}
        ArrayList<Integer> ans = new ArrayList<>();
        System.out.println(ans.size());
        Arrays.sort(arr);
        Arrays.sort(brr);

        ans.add(10);
        ans.add(20);
        ans.add(30);
        System.out.println(ans.size());
    }

}

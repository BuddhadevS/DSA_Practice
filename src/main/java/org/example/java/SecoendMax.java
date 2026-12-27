package org.example.java;

public class SecoendMax {
    public static void main(String[] args) {
        int arr[] = {10,3,4,9,7,8,10,10,9};
        int max =Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        System.out.println("First max number is: "+max);
        int maxx = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>maxx && arr[i]!=max){
                maxx = arr[i];
            }
        }
        System.out.println("Second max number is: "+maxx);
    }
}

package org.example.java;

public class ArrayReverse {
    public static void main(String[] args) {
        int arr[] = {2,4,11,43,6,1,9};
        int i = 0;
        int j =arr.length-1;

        while(i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int x=0; x<arr.length; x++){
            System.out.print(arr[x]+" ");
        }
    }

}

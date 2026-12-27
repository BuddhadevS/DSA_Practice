package org.example.bubbleSort;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[] = {2,6,7,4,8,9,3,1};

       for(int i=0; i<arr.length; i++){
           int min = Integer.MAX_VALUE;
           int index = 0;
           for(int j=i; j<arr.length; j++){
               if(arr[j]<min){
                   min=arr[j];
                   index =j;
               }
           }
           int temp =arr[i];
           arr[i] = arr[index];
           arr[index] =temp;

       }

        for(int a: arr){
            System.out.print(a+" ");
        }
    }
}

package org.example.bubbleSort;

public class Bubblesort {
    public static void main(String[] args) {
        int[] arr = {2,3,4,1,-2,3,5,9,7,6};

            for (int i = 0; i < arr.length-1; i++) {
                int swap =0;
                for (int j = 0; j < arr.length - 1; j++) {
                    if (arr[j] > arr[j+1]) {
                        int temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                        swap++;
                    }
                }
                if(swap==0){
                    break;
                }
            }

        for(int a: arr){
            System.out.print(a+" ");
        }
    }

}

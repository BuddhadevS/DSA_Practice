package org.example.java;

import java.util.Scanner;

public class StartPattern {
    public static void main(String[] args) {
        //print the negative number from array
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array");
        int x =sc.nextInt();
        int arr[] = new int[x];
        int max =arr[0];
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            if(max<arr[i]){
                max =arr[i];

            }
        }
        System.out.println(max);


    }
}

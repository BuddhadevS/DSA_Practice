
package org.example.array;

import java.util.ArrayList;
import java.util.Arrays;

public class UnionOfTwoArray {
    public static void main(String[] args) {

        int arr[] = {5, 6, 3, 2, 1, 4, 5, 6};
        int brr[] = {2, 3};

        // Step 1: Sort both arrays so we can use two pointers
        Arrays.sort(arr);
        Arrays.sort(brr);

        // Step 2: Create an ArrayList to store unique union elements
        ArrayList<Integer> ans = new ArrayList<>();

        // Step 3: Initialize two pointers for both arrays
        int i = 0;
        int j = 0;

        // Step 4: Compare elements while both arrays have elements
        while (i < arr.length && j < brr.length) {

            // Case 1: First array element is smaller
            // Add arr[i] and move pointer i forward
            if (arr[i] < brr[j]) {

                // Check duplicate before adding
                if (ans.isEmpty() || ans.get(ans.size()-1) != arr[i])
                    ans.add(arr[i]);

                i++;
            }

            // Case 2: Second array element is smaller
            // Add brr[j] and move pointer j forward
            else if (arr[i] > brr[j]) {

                // Check duplicate before adding
                if (ans.isEmpty() || ans.get(ans.size()-1) != brr[j])
                    ans.add(brr[j]);

                j++;
            }

            // Case 3: Both elements are equal
            // Add the element only once and move both pointers
            else {

                if (ans.isEmpty() || ans.get(ans.size()-1) != arr[i])
                    ans.add(arr[i]);

                i++;
                j++;
            }
        }

        // Step 5: If elements remain in the first array,
        // add all remaining unique elements
        while (i < arr.length) {

            if (ans.isEmpty() || ans.get(ans.size()-1) != arr[i])
                ans.add(arr[i]);

            i++;
        }

        // Step 6: If elements remain in the second array,
        // add all remaining unique elements
        while (j < brr.length) {

            if (ans.isEmpty() || ans.get(ans.size()-1) != brr[j])
                ans.add(brr[j]);

            j++;
        }

        // Step 7: Print the final union
        System.out.println(ans);
    }
}


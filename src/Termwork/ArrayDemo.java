package Termwork;

import java.util.Arrays;

class ArrayDemo {

    // Overloaded arrayFunc method to find pairs with a specific sum
    void arrayFunc(int[] array, int target) {
        System.out.println("Pairs of elements whose sum is " + target + " are:");
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    System.out.println(array[i] + " + " + array[j] + " = " + target);
                }
            }
        }
    }
    void arrayFunc(int[] A, int p, int[] B, int q) {
        int[] merged = new int[p + q];
        int i = 0, j = 0, k = 0;

        // Merge the two arrays
        while (i < p && j < q) {
            if (A[i] < B[j]) {
                merged[k++] = A[i++];
            } else {
                merged[k++] = B[j++];
            }
        }

        // Copy remaining elements from A
        while (i < p) {
            merged[k++] = A[i++];
        }

        // Copy remaining elements from B
        while (j < q) {
            merged[k++] = B[j++];
        }

        // Fill A with the first p smallest elements
        for (i = 0; i < p; i++) {
            A[i] = merged[i];
        }

        // Fill B with the remaining elements
        for (j = 0; j < q; j++) {
            B[j] = merged[p + j];
        }
    }
    

    public static void main(String[] args) {
        ArrayDemo demo = new ArrayDemo();
        int[] numbers = {4, 6, 5, -10, 8, 5, 20};
        int target = 10;
        
        demo.arrayFunc(numbers, target);
        int[] A = { 1, 5, 6, 7, 8, 10 };
        int[] B = { 2, 4, 9 };
        int p = A.length;
        int q = B.length;

        demo.arrayFunc(A, p, B, q);

        System.out.println("Sorted Arrays:");
        System.out.println("A: " + Arrays.toString(A));
        System.out.println("B: " + Arrays.toString(B));
    }
}

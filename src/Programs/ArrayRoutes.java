package Programs;

import java.util.Arrays;

public class ArrayRoutes {
    // Rotate array in-place by d elemen

        // Function to rotate array in-place by d elements to the left
        static void rotateArr(int arr[], int d) {
            int n = arr.length;
            d = d % n; // To handle if d > n


            reverse(arr, 0, d - 1);
            System.out.println("first d elements"+arr);

            reverse(arr, d, n - 1);
            System.out.println("remianing"+ arr);

            reverse(arr, 0, n - 1);
        }

        // Utility function to reverse a portion of the array
        static void reverse(int[] arr, int left, int right) {
            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        // Main method to test the rotation
        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 4, 5};
            int d = 2;

            System.out.println("Original array: " + Arrays.toString(arr));
            rotateArr(arr, d);
            System.out.println("Rotated array by " + d + " positions: " + Arrays.toString(arr));
        }
    }



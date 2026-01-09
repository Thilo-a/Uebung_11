package h3;

import java.util.Arrays;

public class H3_main {
	public static void main(String[] args) {
        

    }

    
    public static int[] mergeSort(int[] array) {
        
        if (array == null) return null;

        
        if (array.length <= 1) {
            return array;
        }

       
        int midpoint = array.length / 2;

        
        int[] left = Arrays.copyOfRange(array, 0, midpoint);
        
        int[] right = Arrays.copyOfRange(array, midpoint, array.length);

        
        left = mergeSort(left);
        right = mergeSort(right);

        
        return merge(left, right);
    }

    
    private static int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];
        
        int leftPointer = 0;
        int rightPointer = 0;
        int resultPointer = 0;

       
        while (leftPointer < left.length && rightPointer < right.length) {
            if (left[leftPointer] <= right[rightPointer]) {
                result[resultPointer] = left[leftPointer];
                leftPointer++;
            } else {
                result[resultPointer] = right[rightPointer];
                rightPointer++;
            }
            resultPointer++;
        }

       
        while (leftPointer < left.length) {
            result[resultPointer] = left[leftPointer];
            leftPointer++;
            resultPointer++;
        }

        
        while (rightPointer < right.length) {
            result[resultPointer] = right[rightPointer];
            rightPointer++;
            resultPointer++;
        }

        return result;
    }
}

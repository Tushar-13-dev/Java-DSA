class MinMax {
    int min;
    int max;
}

public class MaxMinDivideConquer {

    static MinMax findMinMax(int arr[], int low, int high) {
        MinMax result = new MinMax();

        // Case 1: Only one element
        if (low == high) {
            result.min = arr[low];
            result.max = arr[low];
            return result;
        }

        // Case 2: Two elements
        if (high == low + 1) {
            if (arr[low] > arr[high]) {
                result.max = arr[low];
                result.min = arr[high];
            } else {
                result.max = arr[high];
                result.min = arr[low];
            }
            return result;
        }

        // Divide
        int mid = (low + high) / 2;

        MinMax left = findMinMax(arr, low, mid);
        MinMax right = findMinMax(arr, mid + 1, high);

        // Conquer
        result.min = Math.min(left.min, right.min);
        result.max = Math.max(left.max, right.max);

        return result;
    }

    public static void main(String[] args) {
        int arr[] = {3, 5, 1, 8, 2};

        MinMax result = findMinMax(arr, 0, arr.length - 1);

        System.out.println("Minimum: " + result.min);
        System.out.println("Maximum: " + result.max);
    }
}

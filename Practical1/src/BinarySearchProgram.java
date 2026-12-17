import java.util.*;

public class BinarySearchProgram {
    public static void main(String[] args) {

        int[] arr = {5, 10, 15, 20, 25, 30, 35};
        int key = 25;   // element to search

        int low = 0;
        int high = arr.length - 1;
        int mid;
        int position = -1;

        while (low <= high) {
            mid = (low + high) / 2;

            if (arr[mid] == key) {
                position = mid;
                break;
            }
            else if (arr[mid] < key) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        if (position != -1)
            System.out.println("Element found at index: " + position);
        else
            System.out.println("Element not found");
    }
}

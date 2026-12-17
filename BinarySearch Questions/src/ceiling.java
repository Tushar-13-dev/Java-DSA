//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ceiling {
    public static void main(String[] args) {

        int[] arr= {24,46,77,82,98,112,124};
        int ans =ceilingofNumber(arr,99);
        System.out.println(ans);

    }

    static int ceilingofNumber(int[]arr,int target){

        int start = 0;
        int end = arr.length-1;

        while (start<=end){

            int mid = start+(end-start)/2;

            if (arr[mid]>target){

               end = mid-1;
            }

            else if (arr[mid]<target) {

                start = mid+1;

            }

            else {
                return mid;
            }


        }

        return start;


    }
}
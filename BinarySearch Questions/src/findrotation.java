public class findrotation {

    public static void main(String[] args) {
        int[]arr={15,18,20,25,2,5,8,10};

         int pivot =  countRotation(arr);
        System.out.println(pivot);


    }


    static int countRotation(int[]arr){

        int start =0;
        int end = arr.length-1;

        while (start<=end){


            int mid = start+(end-start)/2;

            if (arr[mid]<arr[mid-1]){


                return mid-1;
            }

            if(arr[mid]>arr[mid+1]){

                return mid;
            }

            if (arr[start]<arr[mid]){

                start =  mid+1;
            }

            if (arr[start]>arr[mid]){

                end = mid-1;
            }



        }

        return -1;


    }



    
}

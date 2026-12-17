public class SecondLargest {
    public static void main(String[] args) {
        int[]arr= {12,35,1,10,34,1};

         int ans = secondLargest(arr);
        System.out.println(ans);


    }

    static int secondLargest(int[]arr){

        int Larget = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length ; i++) {

            if (arr[i]>Larget){

                Larget= secondLargest;
                Larget=arr[i];
            }
           else if (arr[i] >secondLargest &&  arr[i]!= Larget){

               secondLargest =arr[i];
            }
        }

        return secondLargest;





    }
}

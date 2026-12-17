public class evenOdd {
    public static void main(String[] args) {
        int[]arr={3454,78,1112435,1,5,899,23456};

        evenOddCheck(arr);
    }

    static void evenOddCheck(int[]arr){

        int even=0;
        int odd= 0;
        for (int i = 0; i < arr.length ; i++) {

            if (arr[i]%2==0){

                even++;
            }

            else {
                odd++;
            }

        }

        System.out.println("array contains "  + even  + " even digits");
        System.out.println("array contains "  + odd  + " odd digits");

    }

}

public class UniqueNumber {
    public static void main(String[] args) {
        int[]arr ={2,2,1,3,1,4,5,4,5};

        System.out.println(checkUniqueNumber(arr));
    }

    static int checkUniqueNumber(int[]arr){

        int unique =0;
        for (int i = 0; i < arr.length ; i++) {

            unique= unique^arr[i];

        }

        return unique;
    }
}

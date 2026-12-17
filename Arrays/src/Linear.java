public class Linear {
    public static void main(String[] args) {
        int[] arr = {23,46,78,99,88,43};
        int target = 99;
        int ams = range(arr,target,1,4);
        System.out.println(ams );

    }

    static int range(int[] arr, int target,int start,int end){
        if (arr.length==0){
            return -1;
        }
        for (int index = 0; index < end ; index++) {
            if (index==target){
                return index;
            }

        }
        return -1;

    }



}

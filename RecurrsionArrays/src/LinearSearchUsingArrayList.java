import java.util.ArrayList;

public class LinearSearchUsingArrayList {

    public static void main(String[] args) {

        int[]arr = {12,45,55,66,78,99,10,10};

        ArrayList<Integer> list =   new ArrayList<>();

        System.out.println(check2(arr,10,0, list));


    }

    static ArrayList<Integer> check2(int[]arr, int target, int index, ArrayList<Integer>list ){

        if (index  == arr.length){


            return list;
        }

        if (arr[index]== target){

            list.add(index);

        }



            return check2(arr, target, index+1, list);






    }
}

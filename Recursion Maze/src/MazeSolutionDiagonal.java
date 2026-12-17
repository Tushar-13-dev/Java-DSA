import java.util.ArrayList;

public class MazeSolutionDiagonal {

    public static void main(String[] args) {


        String p = "";
        int row = 3;
        int column = 3;

        ArrayList<String> ans = mazePath2(p, row, column);
        System.out.println(ans);
    }

    static ArrayList<String>mazePath2(String p, int row, int column){

        if (row == 1 && column == 1){

            ArrayList<String> list = new ArrayList<>();

            list.add(p);
            return list;


        }

        ArrayList<String> result = new ArrayList<>();

        if (row > 1){


            result.addAll(mazePath2(p+'V', row-1, column));

        }

        if (column > 1){

            result.addAll(mazePath2(p+'H', row, column-1));
        }

        if (row > 1 && column > 1 ){

            result.addAll(mazePath2(p+'D', row-1,column-1));
        }

        return result;






    }


}

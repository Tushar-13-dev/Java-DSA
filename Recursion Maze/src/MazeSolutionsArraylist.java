import java.util.ArrayList;

public class MazeSolutionsArraylist {
    public static void main(String[] args) {

        String p = "";
        int row = 3;
        int column = 3;

        ArrayList<String> ans  = mazePaths(p, row, column);
        System.out.println(ans);

    }

    static ArrayList<String>mazePaths(String p, int row, int column){

        if (row == 1 && column == 1){

            ArrayList<String> list = new ArrayList<>();

            list.add(p);
            return list;

        }

        ArrayList<String> result = new ArrayList<>();

        if (row > 1){

            result.addAll(mazePaths(p+'D',row-1, column));
        }

        if (column > 1){

            result.addAll(mazePaths(p+'R', row, column-1));
        }

        return result;


    }
}
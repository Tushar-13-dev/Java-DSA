public class MazePaths {
    public static void main(String[] args) {

        String p ="";
        int row = 3;
        int column = 3;

        mazePath(p,row,column);

    }

    static void mazePath(String p, int row, int column){

        if (row == 1 && column == 1){

            System.out.println(p);
            return;
        }

        if (row>1){

            mazePath(p+'D', row-1, column);
        }

        if (column>1){

            mazePath(p+'R', row, column-1);
        }





    }
}



public class MazeSolutions {

    public static void main(String[] args) {

        int row = 3;
        int column =3;

        int ans = maze1(row,column);
        System.out.println(ans);
    }

    static int maze1(int row, int column){

        if (row == 1 || column == 1 ){

            return 1;
        }

        int down = maze1(row-1, column);
        int right = maze1(row, column-1);


        return down+right;

    }


}

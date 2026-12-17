public class NqueensAgain {
    public static void main(String[] args) {


    int row =0;

        boolean[][] board = new boolean[4][4];
        queen(board,row);

    }

    static void queen(boolean[][] board, int row){

        if (row == board.length){

            display(board);

            System.out.println();

            return;

        }

//        checking previous column so queen should be at safe place

        for (int col = 0; col < board.length ; col++) {

            if (isSafe(board,row,col)){

                board[row][col] = true;

                queen(board,row+1);

                board[row][col]= false;
            }

        }



    }

    static boolean isSafe(boolean[][] borad, int row , int col){


//        checking above row

        for (int i = 0; i <row ; i++) {

            if (borad[i][col]){

                return false;
            }

        }

//        checking left diagonal

        int r = row-1;
        int c = col-1;

        while (r>=0 && c >=0){


            if (borad[r][c]){

                return false;
            }

            r--;
            c--;
        }


//        checking right diagonal

        r = row-1;
        c = col+1;

        while (r>=0 && c< borad.length){

            if (borad[r][c]){

                return false;
            }

            r--;
            c++;
        }

        return true;






    }

    static void display(boolean[][] board){
        for (int i = 0; i < board.length ; i++) {

            for (int j = 0; j <board[i].length ; j++) {

                if (board[i][j]){

                    System.out.print("Q ");
                }
                else {

                    System.out.print("x ");
                }

            }

            System.out.println();

        }



    }
}

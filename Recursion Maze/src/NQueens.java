public class NQueens {
    public static void main(String[] args) {

       int n= 4;
        boolean[][]board = new boolean[n][n];

        queens(board,0);
    }

    static void queens(boolean[][] board, int row){

        if (row == board.length){
            display(board);
            System.out.println();

            return;
        }

//        Now we ar checking every column of same row

        for (int col =0; col< board.length; col++){

//            creating the isSafe function to check if the columns are safe

            if (isSafe(board, row,col)){

                board[row][col] = true;

                queens(board, row+1);

                board[row][col]= false;
            }

        }


    }

    static boolean isSafe(boolean[][] board, int row, int col){

//        checking if the previous rows are taken

        for (int i = 0; i < row; i++) {

           if (board[i][col]){

               return false;
           }


        }

        int r = row-1;
        int c = col-1;

//        checking left diagonal

        while (r>=0 && c>=0){

            if (board[r][c]){
                return false;
            }

            r--;
            c--;
        }

//        Checking the Right diagonal

        r = row-1;
        c= col+1;

        while (r>=0 && c< board.length){

            if (board[r][c]){
                return false;
            }
            r--;
            c++;

        }

        return true;




    }

    static void display(boolean[][]board){

        for (int i = 0; i < board.length ; i++) {

            for (int j =0; j<board[i].length; j++){

                if (board[i][j]){

                    System.out.print("Q ");
                }
                else {

                    System.out.print("X ");
                }
            }
            System.out.println();




        }


    }

}

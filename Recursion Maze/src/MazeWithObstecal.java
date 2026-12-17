public class MazeWithObstecal {

    public static void main(String[] args) {

        boolean[][] maze = {
                {true, true,true},
                {true, false, true},
                {true, true, true}
        };

        String p = "";
        int row = 0;
        int column = 0;

        restrection(maze, p, row,column);
    }

    static void restrection(boolean[][] maze, String p, int row, int column){

        if (row== maze.length-1 && column == maze[0].length-1){

            System.out.println(p);
            return;
        }

        if (!maze[row][column] ){
            return;
        }

        if (row< maze.length-1){


            restrection(maze, p+'D', row+1, column);
        }

        if (column< maze[0].length-1){

            restrection(maze, p+'R', row, column+1);
        }





    }
}

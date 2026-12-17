public class MazeAllPaths {
    public static void main(String[] args) {

        boolean[][] maze = {
                {true, true, true},
                {true, true, true},
                {true, true, true}
        };

        String p = "";
        int row = 0;
        int column = 0;

        allPaths(maze, p, row, column);
    }

    static void allPaths(boolean[][] maze, String p, int row, int column){

        if (row == maze.length-1 && column == maze[0].length-1 ){

            System.out.println(p);
            return;


        }

        if (!maze[row][column]){

            return;
        }

        maze[row][column] = false;

        if (row < maze.length-1){

            allPaths(maze, p+'D', row+1, column);
        }

        if (column < maze[0].length-1){

            allPaths(maze, p+'R', row, column+1);
        }

        if (row > 0){

            allPaths(maze, p+'U', row-1, column);
        }

        if (column >0 ){

            allPaths(maze, p+'L', row, column-1);
        }

        maze[row][column] = true;







    }


}

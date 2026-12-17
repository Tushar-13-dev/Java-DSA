public class MazeWithobstecalCount {
    public static void main(String[] args) {

        boolean[][] maze = {
                {true, true, true},
                {true, false, true},
                {true, true, true}
        };

        String p = "";
        int row = 0;
        int column = 0;

        int ans = restractionCount(maze,p, row,column);
        System.out.println(ans);
    }

    static int restractionCount(boolean[][] maze, String p, int row, int column){

        if (row== maze.length-1 && column== maze[0].length-1){

            System.out.println(p);
            return 1;
        }

        if (!maze[row][column]){
            return 0;
        }

        int count = 0;

        if (row< maze.length-1){

        count= count+restractionCount(maze, p+'D', row+1, column);
        }

        if (column<maze[0].length-1){

            count = count+restractionCount(maze, p+'R', row, column+1);
        }

        return count;


    }
}

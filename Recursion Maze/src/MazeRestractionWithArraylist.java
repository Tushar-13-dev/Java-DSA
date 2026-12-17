import java.util.ArrayList;

public class MazeRestractionWithArraylist {

    public static void main(String[] args) {

        boolean[][] maze = {
                {true, true, true},
                {true, false, true},
                {true, true, true}
        };

        String p = "";
        int row = 0;
        int column = 0;

        ArrayList<String> ans = mazeRestAL(maze, p, row, column);
        System.out.println(ans);
    }

    static ArrayList<String>mazeRestAL(boolean[][] maze, String p , int row, int column){

        if (row == maze.length-1 && column == maze[0].length-1){

            ArrayList<String>list = new ArrayList<>();
            list.add(p);
            return list;
        }

        if (!maze[row][column]){

            return new ArrayList<>();

        }

        ArrayList<String> result = new ArrayList<>();

        if (row<maze.length-1){

            result.addAll(mazeRestAL(maze, p+'D', row+1, column));


        }

        if (column<maze[0].length-1){

            result.addAll(mazeRestAL(maze, p+'R', row, column+1));

        }

        return result;
    }
}

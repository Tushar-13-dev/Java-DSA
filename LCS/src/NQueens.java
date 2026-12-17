public class NQueens {

    static int count = 0;

    // Function to start solving
    public static void solve(int n) {
        int[] board = new int[n]; // board[i] = column position of queen in row i
        count = 0;
        placeQueen(board, 0, n);
        System.out.println("Total Solutions: " + count);
    }

    // Recursive function to place queens
    public static void placeQueen(int[] board, int row, int n) {
        // If all queens are placed
        if (row == n) {
            count++;
            printBoard(board, n);
            return;
        }

        // Try placing queen in each column
        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row] = col; // place queen
                placeQueen(board, row + 1, n); // move to next row
            }
        }
    }

    // Function to check if position is safe
    public static boolean isSafe(int[] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            // Same column OR diagonal check
            if (board[i] == col ||
                    Math.abs(board[i] - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }

    // Function to print board
    public static void printBoard(int[] board, int n) {
        System.out.println("Solution " + count + ":");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i] == j) {
                    System.out.print("Q ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // Main function
    public static void main(String[] args) {

        System.out.println("Solutions for N = 4");
        solve(4);

        System.out.println("\nSolutions for N = 5");
        solve(5);
    }
}


import java.util.*;

public class PracticalNo6 {

    static int N = 4;
    static int[][] dist = {
            {0, 10, 15, 20},
            {10, 0, 35, 25},
            {15, 35, 0, 30},
            {20, 25, 30, 0}
    };

    static int[][] dp = new int[16][4]; // 2^4 = 16

    // TSP function
    static int tsp(int mask, int pos) {

        // If all cities visited, return to start (0)
        if (mask == (1 << N) - 1) {
            return dist[pos][0];
        }

        // If already calculated
        if (dp[mask][pos] != -1) {
            return dp[mask][pos];
        }

        int ans = Integer.MAX_VALUE;

        // Try visiting all unvisited cities
        for (int city = 0; city < N; city++) {

            if ((mask & (1 << city)) == 0) {

                int newAns = dist[pos][city] +
                        tsp(mask | (1 << city), city);

                ans = Math.min(ans, newAns);
            }
        }

        return dp[mask][pos] = ans;
    }

    public static void main(String[] args) {

        // Initialize dp with -1
        for (int i = 0; i < 16; i++) {
            Arrays.fill(dp[i], -1);
        }

        int result = tsp(1, 0); // Start from city 0

        System.out.println("Minimum Traveling Cost = " + result);
    }
}

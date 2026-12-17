public class Strassen2x2 {

    public static void main(String[] args) {

        // Matrix A
        int[][] A = {
                {1, 2},
                {3, 4}
        };

        // Matrix B
        int[][] B = {
                {5, 6},
                {7, 8}
        };

        int[][] C = strassenMultiply(A, B);

        System.out.println("Result Matrix:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[][] strassenMultiply(int[][] A, int[][] B) {

        int a = A[0][0];
        int b = A[0][1];
        int c = A[1][0];
        int d = A[1][1];

        int e = B[0][0];
        int f = B[0][1];
        int g = B[1][0];
        int h = B[1][1];

        // Strassen's 7 products
        int P1 = a * (f - h);
        int P2 = (a + b) * h;
        int P3 = (c + d) * e;
        int P4 = d * (g - e);
        int P5 = (a + d) * (e + h);
        int P6 = (b - d) * (g + h);
        int P7 = (a - c) * (e + f);

        // Result matrix
        int[][] C = new int[2][2];

        C[0][0] = P5 + P4 - P2 + P6; // C11
        C[0][1] = P1 + P2;           // C12
        C[1][0] = P3 + P4;           // C21
        C[1][1] = P1 + P5 - P3 - P7; // C22

        return C;
    }
}

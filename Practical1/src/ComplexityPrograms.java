public class ComplexityPrograms {
    public static void main(String[] args) {

        // 1. Sum of array elements
        int[] arr = {5, 10, 15, 20, 25};
        int sum = 0;

        for(int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        System.out.println("Sum of array elements = " + sum);


        // 2. Matrix Addition
        int[][] A = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] B = {{9,8,7},{6,5,4},{3,2,1}};
        int[][] add = new int[3][3];

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                add[i][j] = A[i][j] + B[i][j];
            }
        }

        System.out.println("\nMatrix Addition Result:");
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(add[i][j] + " ");
            }
            System.out.println();
        }


        // 3. Matrix Multiplication
        int[][] mul = new int[3][3];

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                for(int k = 0; k < 3; k++) {
                    mul[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        System.out.println("\nMatrix Multiplication Result:");
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(mul[i][j] + " ");
            }
            System.out.println();
        }
    }
}//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

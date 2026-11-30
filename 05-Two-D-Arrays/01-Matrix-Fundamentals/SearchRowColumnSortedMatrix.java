import java.util.Scanner;

public class SearchRowColumnSortedMatrix {
    // Each row and column must be sorted in ascending order.
    static boolean search(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0) {
            return false;
        }
        if (matrix[0] == null) {
            throw new IllegalArgumentException("Matrix must be rectangular");
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        for (int row = 0; row < rows; row++) {
            if (matrix[row] == null || matrix[row].length != cols) {
                throw new IllegalArgumentException("Matrix must be rectangular");
            }
        }
        if (cols == 0) {
            return false;
        }

        int row = 0;
        int col = cols - 1;
        while (row < rows && col >= 0) {
            int value = matrix[row][col];
            if (value == target) {
                return true;
            }
            if (value > target) {
                col--;
            } else {
                row++;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        if (rows < 0 || cols < 0) {
            System.out.println("Dimensions must be non-negative");
            sc.close();
            return;
        }

        int[][] matrix = new int[rows][cols];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                matrix[row][col] = sc.nextInt();
            }
        }
        int target = sc.nextInt();
        System.out.println(search(matrix, target));
        sc.close();
    }
}

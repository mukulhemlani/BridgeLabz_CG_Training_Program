public class pascal_triangle {
    public static void main(String[] args) {
        int rows = 5;
        int[][] triangle = new int[rows][rows];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c <= r; c++) {
                if (c == 0 || c == r) {
                    triangle[r][c] = 1;
                } else {
                    triangle[r][c] = triangle[r - 1][c - 1]
                            + triangle[r - 1][c];
                }

                System.out.print(triangle[r][c] + " ");
            }
            System.out.println();
        }
    }
}

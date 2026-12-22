public class SaddlePoint {
    public static void main(String[] args) {
        int[][] a = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int n = a.length;

        for (int i = 0; i < n; i++) {
            int min = a[i][0];
            int col = 0;

            for (int j = 1; j < n; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    col = j;
                }
            }

            boolean valid = true;

            for (int j = 0; j < n; j++) {
                if ((j != i && a[j][col] >= min) ||
                    (j != col && a[i][j] == min)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                System.out.println("Saddle Point: " + min
                    + " at (Row " + (i + 1)
                    + ", Col " + (col + 1) + ")");
            }
        }
    }
}

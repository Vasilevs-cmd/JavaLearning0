public class Rotated {
    public static int[][] rotatedMatrix(int[][] matrix) {
        int[][] rotatedColors = new int[Main.SIZE][Main.SIZE];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                rotatedColors[j][matrix[i].length - 1 - i] = matrix[i][j];
            }
        }
        return rotatedColors;
    }
}

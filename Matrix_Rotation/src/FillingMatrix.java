import java.util.Random;

public class FillingMatrix {
    public static void fillingMatrix(int[][] matrix) {
        Random random = new Random();
        for (int i = 0; i < Main.SIZE; i++)
            for (int j = 0; j < Main.SIZE; j++) {
                matrix[i][j] = random.nextInt(256);
            }
    }
}

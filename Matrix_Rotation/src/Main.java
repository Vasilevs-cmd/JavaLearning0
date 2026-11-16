import java.util.Scanner;

public class Main {
    public static final int SIZE = 8;

    static void main() {
        int[][] colors = new int[SIZE][SIZE];

        FillingMatrix.fillingMatrix(colors);

        Output.toString(colors);

        System.out.println("\nВведите угол поворота по часовой стрелке (90, 180, 270)");
        Scanner scanner = new Scanner(System.in);

        boolean isValid = false;
        int count = 1;
        while (!isValid) {
            int degree = 0;
            if (scanner.hasNextInt()) {
                degree = scanner.nextInt();
            } else {
                System.out.println("Введено не число.");
                scanner.next();
                continue;
            }

            switch (degree) {
                case 90:
                    isValid = true;
                    break;
                case 180:
                    count = 2;
                    isValid = true;
                    break;
                case 270:
                    count = 3;
                    isValid = true;
                    break;
                default:
                    System.out.println("Не корректное значение угла поворота");
            }
        }

        int[][] rotatedColors = new int[SIZE][SIZE];
        for (int i = 0; i < colors.length; i++) {
            for (int j = 0; j < colors[i].length; j++) {
                rotatedColors[i][j] = colors[i][j];
            }
        }
        for (int i = 0; i < count; i++) {
            rotatedColors = Rotated.rotatedMatrix(rotatedColors);
        }

        Output.toString(rotatedColors);
    }
}

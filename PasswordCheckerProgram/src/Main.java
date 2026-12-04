import java.util.Scanner;

public class Main {
    static void main() {
        PasswordChecker checker = new PasswordChecker();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Введите мин. длину пароля: ");
                checker.setMinLength(Integer.parseInt(scanner.nextLine()));
                break;
            } catch (NumberFormatException e) {
                e.printStackTrace();
                System.out.println("Введено не целое число. Повторите ввод.");
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                System.out.println("Длина пароля не может быть отрицательным числом. Повторите ввод.");
            }
        }

        while (true) {
            try {
                System.out.print("Введите макс. допустимое количество повторений символа подряд: ");
                checker.setMaxRepeats(Integer.parseInt(scanner.nextLine()));
                break;
            } catch (NumberFormatException e) {
                e.printStackTrace();
                System.out.println("Введено не целое число. Повторите ввод.");
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                System.out.println("Значение параметра должно быть хотя бы больше ноля. Повторите ввод.");
            }
        }

        while (true) {
            System.out.print("Введите пароль для проверки или \"end\" для выхода. ");
            String password = scanner.nextLine();
            if (password.equals("end") || password.equals("утв")){
                System.out.println("Программа завершена");
                break;
            }
            boolean isSuccess = checker.verify(password);
            if (isSuccess) {
                System.out.println("Подходит!");
            } else {
                System.out.println("Не подходит!");
            }
        }
    }
}
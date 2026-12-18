import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        ToDoList toDoList = new ToDoList(scanner);
        String choice;

        while (true) {
            System.out.println("Выберите операцию:\n" +
                    "1. Выход из программы\n" +
                    "2. Добавить дело\n" +
                    "3. Показать дела\n" +
                    "4. Удалить дело по номеру\n" +
                    "5. Удалить дело по названию\n" +
                    "6. Удалить дело по ключевому слову");
            System.out.print("Ваш выбор: ");

            choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    scanner.close();
                    return;
                case "2":
                    toDoList.addNewTask();
                    break;
                case "3":
                    toDoList.printToDoList();
                    break;
                case "4":
                    toDoList.deleteByIndices();
                    break;
                case "5":
                    toDoList.deleteByName();
                    break;
                case "6":
                    toDoList.deleteByKeyWord();
                    break;
                default:
                    System.out.println("Нет операции с таким индексом.\n");
                    break;
            }
        }
    }
}

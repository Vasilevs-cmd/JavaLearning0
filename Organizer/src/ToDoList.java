import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class ToDoList {
    private static final List<String> toDoList = new ArrayList<>();
    private final Scanner scanner;

    public ToDoList(Scanner scanner) {
        this.scanner = scanner;
    }

    public void addNewTask() {
        System.out.println("Введите описание нового дела.");
        String newTask = scanner.nextLine();
        if (!newTask.trim().isEmpty()) {
            toDoList.add(newTask);
            System.out.println("Добавлено!\n");
            printToDoList();
        } else {
            System.out.println("Не корректный ввод.\n");
        }
    }

    public void printToDoList() {
        int i = 0;
        System.out.println("Список дел:");
        if (!toDoList.isEmpty()) {
            for (String toDo : toDoList) {
                i++;
                System.out.println(i + ". " + toDo);
            }
            System.out.println();
        } else {
            System.out.println("Список дел пуст.\n");
        }
    }

    public void deleteByIndices() {
        if (!toDoList.isEmpty()) {
            System.out.print("Введите порядковый номер дела, которое необходимо удалить: ");
            int num;
            try {
                num = Integer.parseInt(scanner.nextLine()) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Не корректный ввод.\n");
                return;
            }
            if (num >= 0 && num < toDoList.size()) {
                toDoList.remove(num);
                System.out.println("Удалено!\n");
                printToDoList();
            } else {
                System.out.println("Дела под таким номером нет.\n");
            }
        } else {
            System.out.println("Список дел пуст.\n");
        }
    }

    public void deleteByName() {
        if (!toDoList.isEmpty()) {
            System.out.print("Введите дело, которое хотите удалить: ");
            String toDo = scanner.nextLine();
            if (!toDoList.remove(toDo)) {
                System.out.println("Такого дела в списке нет.\n");
            } else {
                System.out.println("Удалено!\n");
                printToDoList();
            }
        } else {
            System.out.println("Список дел пуст.\n");
        }
    }

    public void deleteByKeyWord() {
        if (!toDoList.isEmpty()) {
            System.out.print("Введите ключевое слово для удаления всех дел с этим словом: ");
            String keyWord = scanner.nextLine();

            if (!keyWord.trim().isEmpty()) {
                Iterator<String> iterator = toDoList.iterator();
                boolean removed = false;

                while (iterator.hasNext()) {
                    String task = iterator.next();
                    if (task.contains(keyWord)) {
                        iterator.remove();
                        removed = true;
                    }
                }
                if (removed) {
                    System.out.println("Удалено!\n");
                    printToDoList();
                } else {
                    System.out.println("Дел с таким словом не найдено.\n");
                }
            } else {
                System.out.println("Не корректный ввод.\n");
            }
        } else {
            System.out.println("Список дел пуст.\n");
        }
    }
}
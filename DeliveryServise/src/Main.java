import java.util.*;

public class Main {

    static void main() {
        Map<Address, Integer> costPerAddress = new HashMap<>(Map.of(
                new Address("Россия", "Санкт-Петербург"), 20,
                new Address("Россия", "Волгоград"), 30,
                new Address("Россия", "Москва"), 10,
                new Address("Франция", "Париж"), 50,
                new Address("Франция", "Марсель"), 55,
                new Address("Франция", "Бордо"), 60,
                new Address("Германия", "Берлин"), 40,
                new Address("Германия", "Гамбург"), 45,
                new Address("Германия", "Потсдам"), 45));

        int totalCost = 0;
        Scanner scanner = new Scanner(System.in);
        Set<String> countries = new HashSet<>();
        Map<Address, Integer> order = new HashMap<>();
        while (true) {
            System.out.println("Заполнение нового заказа или \"end\" для выхода.");
            System.out.print("Введите страну доставки: ");
            String country = scanner.nextLine().trim();
            if (country.equalsIgnoreCase("end") || country.equalsIgnoreCase("утв")) {
                scanner.close();
                return;
            }
            System.out.print("Введите город доставки: ");
            String city = scanner.nextLine().trim();
            if (city.equalsIgnoreCase("end") || city.equalsIgnoreCase("утв")) {
                scanner.close();
                return;
            }

            Address tmpOrder = new Address(country, city);
            if (!costPerAddress.containsKey(tmpOrder)) {
                System.out.println("Доставки по этому адресу нет.");
                continue;
            }

            String weight = "";
            int mass = 0;
            boolean isMassNumber = false;
            while (!isMassNumber) {
                System.out.print("Введите массу доставляемого груза(кг): ");
                weight = scanner.nextLine().trim();
                try {
                    if (Integer.parseInt(weight) > 0) {
                        mass = Integer.parseInt(weight);
                        isMassNumber = true;
                    } else {
                        System.out.println("Масса доставляемого груза должна быть больше нуля.");
                    }
                } catch (NumberFormatException e) {
                    if (weight.equalsIgnoreCase("end") || weight.equalsIgnoreCase("утв")) {
                        scanner.close();
                        return;
                    } else {
                        System.out.println("Введено не число");
                    }
                }
            }

            int coast = costPerAddress.get(tmpOrder) * mass;
            order.put(tmpOrder, coast);
            countries.add(country);
            totalCost +=coast;
            System.out.println("Стоимость доставки составит: " + coast + "руб.");
            System.out.println("Общая стоимость всех доставок: " + totalCost + "руб.");
            System.out.println("Количество уникальных стран для доставки " + countries.size());
        }
    }
}


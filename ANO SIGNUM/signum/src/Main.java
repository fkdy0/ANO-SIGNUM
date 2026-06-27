import java.time.Year;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int currentYear = Year.now().getValue();

        System.out.println("Учет сотрудников и кураторов практической подготовки АНО \"СИГНУМ\"");

        int workerCount = readPositiveInt(scanner, "Введите количество работников: ");
        ArrayList<Worker> workers = new ArrayList<>();

        for (int i = 0; i < workerCount; i++) {
            System.out.println("\nВведите данные работника №" + (i + 1) + ":");

            String fullName = readRequiredText(scanner, "Введите ФИО: ");
            String position = readRequiredText(scanner, "Введите должность: ");
            double salary = readNonNegativeDouble(scanner, "Введите зарплату: ");
            int startYear = readStartYear(scanner, "Введите год поступления на работу: ", currentYear);
            String activityArea = readRequiredText(scanner, "Введите направление деятельности: ");

            Worker worker = new Worker(fullName, position, salary, startYear, activityArea);
            workers.add(worker);
        }

        int minimumExperience = readNonNegativeInt(scanner, "Введите минимальный стаж для поиска: ");

        ArrayList<Worker> matchingWorkers = new ArrayList<>();
        for (Worker worker : workers) {
            if (worker.hasExperienceMoreThan(minimumExperience, currentYear)) {
                matchingWorkers.add(worker);
            }
        }

        if (matchingWorkers.isEmpty()) {
            System.out.println("Работников с таким стажем не найдено");
        } else {
            System.out.println("\nРаботники со стажем больше " + minimumExperience + " лет:");
            for (Worker worker : matchingWorkers) {
                worker.displayInfo();
                System.out.println("Стаж: " + worker.calculateExperience(currentYear) + " лет");
                System.out.println();
            }
        }

        for (Worker worker : workers) {
            worker.close();
        }

        scanner.close();
    }

    // Проверка положительного целого числа
    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
                System.out.println("Значение должно быть больше нуля.");
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    // Проверка неотрицательного целого числа
    private static int readNonNegativeInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= 0) {
                    return value;
                }
                System.out.println("Значение не может быть отрицательным.");
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    // Проверка неотрицательного числа
    private static double readNonNegativeDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value >= 0) {
                    return value;
                }
                System.out.println("Зарплата не может быть отрицательной.");
            } catch (NumberFormatException e) {
                System.out.println("Введите число.");
            }
        }
    }

    // Проверка года поступления
    private static int readStartYear(Scanner scanner, String prompt, int currentYear) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value <= currentYear) {
                    return value;
                }
                System.out.println("Год поступления не может быть больше текущего года.");
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    // Проверка непустой строки
    private static String readRequiredText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Значение не может быть пустым.");
        }
    }
}

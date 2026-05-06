package ua.edu.sumdu.j2se.pr2;

import java.util.Scanner;
import java.util.Random;

/**
 * Програма, що імітує гру в кубики (ПР №2).
 * Виконав: Крамськой Іван, група ІН-31/2 (Варіант 5 -> 1).
 */
public class DiceGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== Імітація гри в кубики ===");
        System.out.println("Студент: Крамськой Іван | Варіант: 5 (виконує 1)");
        System.out.print("Введіть кількість кидків (від 1 до 10): ");

        // Валідація: чи введено число
        if (!scanner.hasNextInt()) {
            System.out.println("❌ Помилка: Введено не число.");
            return;
        }

        int rollsCount = scanner.nextInt();

        // Валідація діапазону
        if (rollsCount < 1 || rollsCount > 10) {
            System.out.println("❌ Помилка: Кількість кидків має бути від 1 до 10.");
            return;
        }

        // Змінні для статистики
        int maxVal = 0;
        int minVal = 7;
        int count1 = 0, count2 = 0, count3 = 0, count4 = 0, count5 = 0, count6 = 0;

        System.out.println("\n--- Процес кидання кубиків ---");
        for (int i = 1; i <= rollsCount; i++) {
            int result = random.nextInt(6) + 1; // Генерація числа від 1 до 6
            System.out.println("Кидок #" + i + ": випало " + result);

            // Знаходження макс/мін
            if (result > maxVal) maxVal = result;
            if (result < minVal) minVal = result;

            // Підрахунок кількості випадінь кожного числа (switch)
            switch (result) {
                case 1: count1++; break;
                case 2: count2++; break;
                case 3: count3++; break;
                case 4: count4++; break;
                case 5: count5++; break;
                case 6: count6++; break;
            }
        }

        // Виведення результатів
        System.out.println("\n=== СТАТИСТИКА ГРИ ===");
        System.out.println("1 випало: " + count1 + " раз(ів)");
        System.out.println("2 випало: " + count2 + " раз(ів)");
        System.out.println("3 випало: " + count3 + " раз(ів)");
        System.out.println("4 випало: " + count4 + " раз(ів)");
        System.out.println("5 випало: " + count5 + " раз(ів)");
        System.out.println("6 випало: " + count6 + " раз(ів)");
        System.out.println("-----------------------");
        System.out.println("Найбільше значення: " + maxVal);
        System.out.println("Найменше значення: " + minVal);

        scanner.close();
    }
}

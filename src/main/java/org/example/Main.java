package org.example;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileService fileService = new FileService();

        try {
            System.out.println("--- Пошук рядка з максимальною кількістю слів ---");

            // Отримуємо дані від користувача
            System.out.print("Введіть назву файлу (наприклад, input.txt): ");
            String fileName = scanner.nextLine();

            List<String> inputLines = new ArrayList<>();
            System.out.println("Введіть рядки (пишіть 'end' для завершення):");

            while (true) {
                String line = scanner.nextLine();
                if (line.equals("end")) break;
                inputLines.add(line);
            }

            // Викликаємо сервіс для збереження
            fileService.saveToFile(fileName, inputLines);
            System.out.println("Дані збережено.");

            // Викликаємо сервіс для отримання результату
            System.out.println("\n--- Результат аналізу ---");
            String result = fileService.findMaxWordsLineInFile(fileName);
            System.out.println(result);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Помилка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

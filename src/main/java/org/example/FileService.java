package org.example;
import java.io.*;
import java.util.List;

public class FileService {

    // Метод для збереження списку рядків у файл (Серіалізація)
    public void saveToFile(String fileName, List<String> data) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(fileName);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(data); // записуємо весь список як один об'єкт
        }
    }

    // Метод для зчитування списку рядків з файлу (Десеріалізація)
    private List<String> readFromFile(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            // Зчитуємо об'єкт і перетворюємо його назад у список рядків
            return (List<String>) ois.readObject();
        }
    }

    // Метод для пошуку рядка з максимальною кількістю слів
    public String findMaxWordsLineInFile(String fileName) throws IOException, ClassNotFoundException {
        // Спочатку читаємо дані з файлу
        List<String> lines = readFromFile(fileName);
        String maxWordsLine = "";
        int maxWordsCount = 0;

        for (String line : lines) {
            if (line == null || line.isEmpty()) continue; // Пропускаємо пусті рядки
            // Розбиваємо рядок на слова і рахуємо їх
            String[] words = line.split("\\s+");

            if (words.length > maxWordsCount) {
                maxWordsCount = words.length;
                maxWordsLine = line;
            }
        }
        return "Рядок: \"" + maxWordsLine + "\" (Кількість слів: " + maxWordsCount + ")";
    }
}

package ru.mirea.chuk;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст для записи в файл:");
        String inputText = scanner.nextLine();

        try (FileWriter writer = new FileWriter("task1.txt", false)) {
            writer.write(inputText);
            writer.flush();
            System.out.println("Текст успешно записан в файл 'task1.txt'");
        } catch (IOException ex) {
            System.out.println("Ошибка при записи в файл: " + ex.getMessage());
        }
        scanner.close();
    }
}

package ru.mirea.chuk;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Текущее содержимое файла:");
        try (java.io.FileReader reader = new java.io.FileReader("task1.txt")) {
            int character;
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println();
        } catch (IOException ex) {
            System.out.println("Файл не существует или не может быть прочитан.");
        }
        System.out.println("\nВведите новый текст для замены содержимого файла:");
        String newText = scanner.nextLine();

        try (FileWriter writer = new FileWriter("task1.txt", false)) {
            writer.write(newText);
            writer.flush();
            System.out.println("Содержимое файла успешно заменено!");
        } catch (IOException ex) {
            System.out.println("Ошибка при записи в файл: " + ex.getMessage());
        }
        scanner.close();
    }
}
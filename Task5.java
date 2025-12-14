package ru.mirea.chuk;
import java.io.FileReader;
import java.io.IOException;

public class Task5 {
    public static void main(String[] args) {
        System.out.println("Содержимое файла 'task1.txt':");
        try (FileReader reader = new FileReader("task1.txt")) {
            int character;
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
        } catch (IOException ex) {
            System.out.println("Ошибка при чтении файла: " + ex.getMessage());
        }
    }
}

package main.java.ru.zinkin.tasktracker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите слово: ");
        String s = scanner.nextLine();          // Ввод

        s = s.toLowerCase();                    // Приведение к нижнему регистру
        int left = 0;                           // Левый указатель
        int right = s.length() - 1;             // Правый указатель

        while (left < right) {                  // Условие цикла
            if (s.charAt(left) != s.charAt(right)) {  // Проверка неравенства
                System.out.println("Не палиндром");
                return;                         // НЕМЕДЛЕННЫЙ выход из программы
            }
            left++;                             // Сдвиг указателей
            right--;
        }

        System.out.println("Палиндром");
    }
}
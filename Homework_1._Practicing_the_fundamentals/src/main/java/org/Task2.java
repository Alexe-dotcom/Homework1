package org;

// 2 задание тоже сделал двумя способами (через max и if else), все так же для тренеровки.
public class Task2 {
    public static void main(String[] args) {
        int a = 15;
        int b = 23;

        int max = (a > b) ? a : b;
        System.out.println("Максимум: " + max); // 1 способ.

        if (a > b) {
            System.out.println("Максимум: " + a);
        } else {
            System.out.println("Максимум: " + b); // 2 способ.
        }
    }
}

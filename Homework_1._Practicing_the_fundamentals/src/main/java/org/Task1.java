package org;

// 1 задание на 2 проверки разными способами (через boolean и if else) для тренеровки.
public class Task1 {
    public static void main(String[] args) {
        int number = 7;
        boolean even = (number % 2 == 0);
        System.out.println(even); // 1 способ.
        if (even) {
            System.out.println("Четное число (True)");
        }
        else {
            System.out.println("Нечетное число (False)"); // 2 способ.
        }
    }
}
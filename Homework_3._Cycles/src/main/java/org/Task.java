package org;

public class Task {
    public static void main(String[] args) {

        for (int number = 10; ; number++) {
            if (number % 7 == 0 && number % 2 != 0) {
                System.out.println("Первое подходящее число: " + number);
                break;
            }
        }
    }
}
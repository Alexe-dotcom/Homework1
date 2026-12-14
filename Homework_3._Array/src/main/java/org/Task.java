package org;

import java.util.Arrays;

public class Task {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int)
                    (Math.random() * 100) + 1;
        }
        System.out.println("Исходный массив: " + Arrays.toString(numbers));
        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];
        int evenCount = 0;
        int oddCount = 0;

        for (int num : numbers) {
            sum += num;
            if (num > max) max = num;
            if (num < min) min = num;

            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        double average = (double) sum / numbers.length;

        System.out.println("Сумма: " + sum);
        System.out.println("Среднее: " + average);
        System.out.println("Максимум: " + max);
        System.out.println("Минимум: " + min);
        System.out.println("Четных: " + evenCount);
        System.out.println("Нечетных: " + oddCount);

        int[] reversed = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            reversed[i] = numbers[numbers.length - 1 - i];
        }
        System.out.println("Развернутый массив: " + Arrays.toString(reversed));

        Arrays.sort(numbers);
        System.out.println("Отсортированный массив: " + Arrays.toString(numbers));
    }
}
package org;

public class Task4 {
    public static void main(String[] args) {
        int year = 2024;

        if (year % 400 == 0) {
            System.out.println("Год - високостный");
        } else if (year % 100 == 0) {
            System.out.println("Год - не високостный");
        } else if (year % 4 ==0) {
            System.out.println("Год - високостный");
        } else {
            System.out.println("Год - не високостный");
        }
    }
}

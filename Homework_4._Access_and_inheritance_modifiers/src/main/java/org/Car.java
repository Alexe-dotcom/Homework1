package org;

public class Car extends Transport {

    private static boolean isBox;

    public Car(float speed, int weight, String color, byte[] coordinate) {
        super(speed, weight, color, coordinate);
    }

    public Car(float speed, int weight, String color, byte[] coordinate, boolean isBox) {
        super(speed, weight, color, coordinate);
        this.isBox = isBox;
    }

    public static void setBox(boolean box) {
        isBox = box;
    }

    public static void getBox() {
        if(isBox)
            System.out.println("Коробка: автоматическая");
        else
            System.out.println("Коробка: механическая");
    }
}

package org;

// Соединил 2 д/з в одно где написал код, затрагивающий как модификаторы доступа и конструкторы, так и наследственность.
// д/з выполнял самостоятельно, руководствуясь видео, которое мне скинул Пётр!

public class Vehicle{
    public static void main(String[] args) {
        Car BMW = new Car(250.5f, 2500, "Black", new byte[] {100, 0, 120}, true);
        Car.setBox(true);
        Car.getBox();


        Truck truck = new Truck(5600, "Blue", new byte[] {0, 0, 0});
        Truck.setLoaded(true);
        Truck.getLoaded();
    }
}
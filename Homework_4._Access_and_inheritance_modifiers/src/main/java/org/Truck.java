package org;

public class Truck extends Transport {

    private static boolean isLoaded;

    public Truck(int weight, String color, byte[] coordinate) {
        super(weight, color, coordinate);
    }

    public Truck(int weight, String color, byte[] coordinate, boolean isLoaded) {
        super(weight, color, coordinate);
    }

        public static void setLoaded(boolean loaded){
            isLoaded = loaded;
        }

        public static void getLoaded () {
            if (isLoaded)
                System.out.println("Грузовик загружен");
            else
                System.out.println("рузовик не загружен");
        }
    }


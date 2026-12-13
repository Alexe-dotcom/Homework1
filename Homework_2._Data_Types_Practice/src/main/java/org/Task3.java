package org;

public class Task3 {
    public static void main(String[] args) {
        final double PRICE_PER_KG = 250.50;
        final double DISCOUNT = 0.10;
        final int MIN_KG_FOR_DISCOUNT = 10;

        double weight = 15.0;
        double priceWithoutDiscount = weight * PRICE_PER_KG;
        if (weight >= MIN_KG_FOR_DISCOUNT) {
            double DiscountAmount = priceWithoutDiscount * DISCOUNT;
            priceWithoutDiscount = priceWithoutDiscount - DiscountAmount;
            System.out.println("Скидка получена!");
        } else {
            System.out.println("Скидка не пременена");
        }
        System.out.println("Итоговая стоимость: " + priceWithoutDiscount + " руб.");
    }
}

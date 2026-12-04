package com.pluralsight;

public class Cheese {
    private Size size;
    private CheeseType cheese_Type;
    private boolean isExtra;

    public Cheese(Size size, CheeseType cheese_Type, boolean isExtra) {
        this.size = size;
        this.cheese_Type = cheese_Type;
        this.isExtra = isExtra;

    }
    public CheeseType getCheese_Type() {
        return cheese_Type;
    }
    public boolean isExtra() {
        return isExtra;
    }

    public Size getSize() {
        return size;
    }

    public double cheesePrice() {
        double cheeseTotalPrice = 0;

        switch (this.getSize()) {
            case SMALL -> {
                cheeseTotalPrice += 0.75;
                if (this.isExtra()) {
                    cheeseTotalPrice += 0.30;
                }
            }
            case MEDIUM -> {
               cheeseTotalPrice += 1.50;
                if (this.isExtra()) {
                    cheeseTotalPrice += 0.60;
                }
            }
            case LARGE -> {
                cheeseTotalPrice += 2.25;
                if (this.isExtra()) {
                    cheeseTotalPrice += 0.90;
                }
            }
        }
        return cheeseTotalPrice;
    }

    @Override
    public String toString() {
        return cheese_Type.toString();
    }
}

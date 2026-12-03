package com.pluralsight;

public class Meat {
    private MeatType meatType;
    private boolean isExtra;
    private Size size;


    public Meat(MeatType meatType, boolean isExtra, Size size) {
        this.meatType = meatType;
        this.isExtra = isExtra;
        this.size = size;

    }

    public MeatType getMeatType() {
        return meatType;
    }

    public boolean isExtra() {
        return isExtra;
    }

    public Size getSize() {
        return size;
    }

    public double meatPrice() {
        double meatTotalPrice = 0;

        switch (this.getSize()) {
            case SMALL -> {
                meatTotalPrice += 1.00;
                if (this.isExtra()) {
                    meatTotalPrice += 0.50;
                }
            }
            case MEDIUM -> {
                meatTotalPrice += 2.00;
                if (this.isExtra()) {
                    meatTotalPrice += 1.00;
                }
            }
            case LARGE -> {
                meatTotalPrice += 3.00;
                if (this.isExtra()) {
                    meatTotalPrice += 1.50;
                }
            }
        }
        return meatTotalPrice;

    }

}

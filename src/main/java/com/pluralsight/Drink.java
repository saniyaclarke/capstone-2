package com.pluralsight;

public class Drink extends MenuItem {
    private String flavor;
    private Size size;

    public Drink(Size size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }


    public double getPrice() {
        double price = 0;

        if (this.size == Size.SMALL) {
            price += 2.00;
        } else if (this.size == Size.MEDIUM) {
            price += 2.50;
        } else if (this.size == Size.LARGE) {
            price += 3.00;
        }

        return price;
    }
    @Override
    public String toString(){
        return  this.size + "Drink";
    }

}

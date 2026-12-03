package com.pluralsight;

import java.util.ArrayList;

public class Pizza extends MenuItem {
    private Size size = Size.SMALL;
    private Crust crust;
    private boolean crustStuffed;
    private Sauce sauce;
    private Cheese cheese;
    private boolean extraCheese;
    private boolean extraMeat;
    private ArrayList<RegularToppings> regularToppings; //= new ArrayList<>();
    private ArrayList<Meat> meat; //= new ArrayList<>();

    public Pizza(Size size, Crust crust, boolean crustStuffed, Sauce sauce, Cheese cheese, boolean extraMeat) {
       if(this.size != null){
           this.size = size;
       }
        this.crust = crust;
        this.crustStuffed = crustStuffed;
        this.sauce = sauce;
        this.cheese = cheese;
        this.extraMeat = extraMeat;
        this.regularToppings = new ArrayList<>();
        this.meat = new ArrayList<>();
    }
    public Size getSize() {
        return size;
    }
    public void setSize(Size size) {
        this.size = size;
    }
    public Crust getCrust() {
        return crust;
    }

    public void setCrust(Crust crust) {
        this.crust = crust;
    }

    public boolean isCrustStuffed() {
        return crustStuffed;
    }

    public void setCrustStuffed(boolean crustStuffed) {
        this.crustStuffed = crustStuffed;
    }
    public Sauce getSauce() {
        return sauce;
    }

    public void setSauce(Sauce sauce) {
        this.sauce = sauce;

    } public Cheese getCheese() {
        return cheese;
    }

    public void setCheese(Cheese cheese) {
        this.cheese = cheese;
    }

    public boolean isExtraCheese() {
        return extraCheese;
    }

    public void setExtraCheese(boolean extraCheese) {
        this.extraCheese = extraCheese;
    }

    public double cheesePrice() {
        double cheeseTotal = 0;

        if (this.cheese != null) {
            if (this.size == Size.SMALL) {
                cheeseTotal += 0.75;
            } else if (this.size == Size.MEDIUM) {
                cheeseTotal += 1.50;
            } else if (this.size == Size.LARGE) {
                cheeseTotal += 2.25;
            }
            if(extraCheese){
                if (this.size == Size.SMALL) {
                    cheeseTotal += 0.30;
                } else if (this.size == Size.MEDIUM) {
                    cheeseTotal += 0.60;
                } else if (this.size == Size.LARGE) {
                    cheeseTotal += 0.90;
                }
            }
        }
        return cheeseTotal;
    }

    public boolean isExtraMeat() {
        return extraMeat;
    }

    public void setExtraMeat(boolean extraMeat) {
        this.extraMeat = extraMeat;
    }

    public ArrayList<RegularToppings> getRegularToppings() {
        return regularToppings;
    }

    public void addRegularToppings(RegularToppings regularToppings) {
        if (regularToppings != null)// Allows any null submissions to not get added to the list
            this.regularToppings.add(regularToppings);
    }

    public ArrayList<Meat> getMeat() {
        return meat;
    }

    public void addMeat(Meat meat) {
        if (meat != null)// Allows any null submissions to not get added to the list
            this.meat.add(meat);

    }
    public double meatPrice() {
        double meatTotal = 0;

        if (this.meat != null && !this.meat.isEmpty()) {
            if (this.size == Size.SMALL) {
                meatTotal += 1.00;
            } else if (this.size == Size.MEDIUM) {
                meatTotal += 2.00;
            } else if (this.size == Size.LARGE) {
                meatTotal += 3.00;
            }
            if(extraMeat){
                if (this.size == Size.SMALL) {
                    meatTotal += 0.50;
                } else if (this.size == Size.MEDIUM) {
                    meatTotal += 1.00;
                } else if (this.size == Size.LARGE) {
                    meatTotal += 1.50;
                }
            }
        }
        return meatTotal;
    }

    public double getPrice() {
        double price = 0 ;

        if (this.size == Size.SMALL) {
            price += 8.50;
        }
        else if (this.size == Size.MEDIUM) {
             price += 12.00;
        } else if (this.size == Size.LARGE) {
            price += 16.50;
        }
        if (crustStuffed){
            price += 2.50;
        }
        price += meatPrice() + cheesePrice();

        return price ;
    }
}

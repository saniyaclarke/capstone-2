package com.pluralsight;

import java.util.ArrayList;

public class Pizza extends MenuItem {
    private Size size = Size.SMALL;
    private Crust crust = Crust.REGULAR;
    private boolean crustStuffed;
    private Sauce sauce;
    private Cheese cheese;
    private ArrayList<RegularTopping> regularToppings; //= new ArrayList<>();
    private ArrayList<Meat> meats; //= new ArrayList<>();

    public Pizza(Size size, Crust crust, boolean crustStuffed, Sauce sauce, Cheese cheese) {
       if(size != null){
           this.size = size;
       }
       if(crust != null){
           this.crust = crust;
       }
        this.crustStuffed = crustStuffed;
        this.sauce = sauce;
        this.cheese = cheese;
        this.regularToppings = new ArrayList<>();
        this.meats = new ArrayList<>();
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
        }
        return cheeseTotal;
    }
    public void addCheese(Cheese cheese){
        if (cheese != null){
            this.cheese = cheese;

        }
    }
    public ArrayList<RegularTopping> getRegularToppings() {
        return regularToppings;
    }
    public void addRegularToppings(RegularTopping regularTopping) {
        if (regularTopping != null)// Allows any null submissions to not get added to the list
            this.regularToppings.add(regularTopping);
    }
    public ArrayList<Meat> getMeat() {
        return meats;
    }
    public void addMeat(Meat meat) {
        if (meat != null) {// Allows any null submissions to not get added to the list
            this.meats.add(meat);
        }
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
        price += cheesePrice();

        for(Meat meatI : meats){
            price += meatI.meatPrice();

        }
        return price ;
    }
}

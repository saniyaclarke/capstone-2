package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Pizza extends MenuItem {
    private Size size;
    private String crust;
    private Boolean stuffedCrust;
    private ArrayList<RegularToppings> regularToppings; //= new ArrayList<>();
    private ArrayList<PremiumToppings> premiumToppings; //= new ArrayList<>();

    public Pizza(Size size, String crust, Boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        this.regularToppings = new ArrayList<>();
        this.premiumToppings = new ArrayList<>();
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public Boolean getStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(Boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public ArrayList<RegularToppings> getRegularToppings() {
        return regularToppings;
    }

    public void addRegularToppings(RegularToppings regularToppings) {
        if (regularToppings != null)// Allows any null submissions to not get added to the list
            this.regularToppings.add(regularToppings);
    }

    public ArrayList<PremiumToppings> getPremiumToppings() {
        return premiumToppings;
    }

    public void addPremiumToppings(PremiumToppings premiumToppings) {
        if (premiumToppings != null)// Allows any null submissions to not get added to the list
            this.premiumToppings.add(premiumToppings);
    }


    public double getPrice() {
        double price = 0 ;

        if (this.size == Size.Small) {
            price += 8.50;
        }
        else if (this.size == Size.Medium) {
             price += 12.00;
        } else if (this.size == Size.Large) {
            price += 16.50;
        }
        return price;
    }
}

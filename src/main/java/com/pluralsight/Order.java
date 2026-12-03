package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private ArrayList<MenuItem> item;

    public Order() {
        this.item = new ArrayList<>();
    }
    public void addItem(MenuItem item) {
        if (item != null) {
            this.item.add(item);
        }
    }
    public double getOrderTotal(){
        double orderTotal = 0;

        for(MenuItem menuItem : this.item){
            if(menuItem != null){
                orderTotal += menuItem.getPrice();

            }
        }
        return orderTotal;
    }
    public boolean isEmpty(){
        return item.isEmpty();
    }
}
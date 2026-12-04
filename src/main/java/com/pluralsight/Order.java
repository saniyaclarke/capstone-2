package com.pluralsight;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Order {
    private ArrayList<MenuItem> items;
    private LocalDateTime submittedAt;

    public Order(LocalDateTime submittedAt) {
        this.items = new ArrayList<>();
        this.submittedAt = submittedAt;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }

    public void addItem(ArrayList<MenuItem> itemsToAdd) {

        if(itemsToAdd == null) {
            return;
        }
        for( MenuItem itemI: itemsToAdd){
            if(itemI != null){
                this.items.add(itemI);

            }
        }
    }
    public void removeItem(ArrayList<MenuItem> itemsToRemove){
        for(MenuItem itemI : itemsToRemove){
            this.items.remove(itemI);
        }
    }
    public void clearOrder(){
        this.items.clear();
    }

    public double getFinalTotal(){
        double orderTotal = 0;

        for(MenuItem itemI : this.items){
            if(itemI != null){
                orderTotal += itemI.getPrice();

            }
        }
        return orderTotal;
    }
    public boolean isEmpty(){
        return items.isEmpty();
    }
}
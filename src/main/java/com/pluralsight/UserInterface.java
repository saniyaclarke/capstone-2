package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pizza p1 = new Pizza(Size.SMALL, Crust.REGULAR, false, null, new Cheese(Size.SMALL, CheeseType.FETA, false));

        System.out.println(" " + p1.getPrice() +" " +  p1.getCheese() + " " +  p1.getMeat());

    }
}
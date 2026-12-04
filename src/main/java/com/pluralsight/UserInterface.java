package com.pluralsight;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pizza p1 = new Pizza(Size.SMALL, Crust.REGULAR, true, Sauce.BBQ, new Cheese(Size.SMALL, CheeseType.FETA, false));
        ArrayList<MenuItem> item = new ArrayList<>();
        item.add(p1);
        item.add(new Drink(Size.SMALL, "COKE"));
        item.add(new GarlicKnots());


        Order o1 = new Order(LocalDateTime.now());
        o1.addItem(item);

        System.out.println(item);

        item.remove(0);
        System.out.println(item);




      //  Order order1()
           // saveTransaction();
        ;;
    }
}
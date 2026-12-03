package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CheeseTest {

    @Test
    void CheesePrice() {
        Size sz = Size.LARGE;
        CheeseType cheeseOption = CheeseType.FETA;
        boolean isExtra = true;


        Cheese cheese1 = new Cheese (sz, cheeseOption, isExtra);

        double expected = 3.15;
        double actual = cheese1.cheesePrice();

        assertEquals(expected, actual);








    }
}
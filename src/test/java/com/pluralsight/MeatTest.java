package com.pluralsight;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

class MeatTest {

    @org.junit.jupiter.api.Test
    void meatPrice() {

        MeatType m1 = MeatType.HAM;
        boolean extra = false;
        Size sz = Size.LARGE;

        Meat meat1 = new Meat (m1, extra, sz);

        double expected = 3.00;
        double actual = meat1.meatPrice();

        assertEquals(expected, actual);
    }
}
package com.pluralsight;

import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ReceiptTracker {
    private ArrayList<Order> orders;

    public ReceiptTracker(ArrayList<Order> orders) {
        this.orders = orders;
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public void saveReceipt(Order orderAdded) {
        if (orderAdded == null || orderAdded.isEmpty()) {
            return;
        }
        for (Order currentOrder : orders) {
            String fileStamp = currentOrder.getSubmittedAt().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        }
    }

    public static void saveTransaction(String fileStamp, Order currentOrder) {

        String receiptPath = "src/main/resources/receipts/" + fileStamp + ".txt";
        try {
            FileWriter fileWriter = new FileWriter(receiptPath);
            fileWriter.write("\"Order Receipt - Pizza-Licioussssss\" \n");
            for (MenuItem item : currentOrder.getItems()) {
                fileWriter.write(item + " | " + item.getPrice() + "\n");
            }
            fileWriter.write("Subtotal: $ " + currentOrder.getFinalTotal());
            {
            }
            fileWriter.close();
        } catch (IOException e){
            System.out.println("Issue with file,");
        }
    }

}


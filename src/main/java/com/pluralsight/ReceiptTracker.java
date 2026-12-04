package com.pluralsight;

import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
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

    public void saveReceipt(ArrayList<Order> odersToSave) {
        if (odersToSave == null || odersToSave.isEmpty()){
            return;
        }
        for(Order currentOrder : odersToSave){

            if (currentOrder == null || currentOrder.isEmpty() || currentOrder.getSubmittedAt() == null) {
                continue;
            }

            String fileStamp = currentOrder.getSubmittedAt().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
            saveTransaction(fileStamp, currentOrder);

        }
    }

    public static void saveTransaction(String fileStamp, Order currentOrder) {
        DecimalFormat priceFormat = new DecimalFormat("0.00");

        String receiptPath = "src/main/resources/receipts/" + fileStamp + ".txt";
        try {
            FileWriter fileWriter = new FileWriter(receiptPath);
            fileWriter.write("\"Order Receipt - Pizza-Licioussssss\" \n");
            for (MenuItem item : currentOrder.getItems()){
                String itemPrice = priceFormat.format(item.getPrice());
                fileWriter.write(item + " | " + itemPrice + "\n");
            }
            fileWriter.write("Subtotal: $ " + priceFormat.format(currentOrder.getFinalTotal()));
            {
            }
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("Issue with file,");
        }

    }
}

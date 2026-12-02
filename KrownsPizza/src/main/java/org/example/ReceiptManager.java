package org.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {

    private String receiptFolder = "receipts";

    public void saveReceipt(Order order) {

        File folder = new File(receiptFolder);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));

        String fileName = receiptFolder + "/" + timestamp + ".txt";

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName))) {

            writer.write(order.getOrderDetails());

            System.out.println("Receipt saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving receipt.");
        }
    }
}
//
// Title: Stock Market Investment Helper (Question 1)
// Author: Kayra Arı-Elçin Karagül
// ID: 10001507-10885319050
// Section: 4
// Assignment: 4
// Description: This program helps Charlie invest in stocks by managing
//              stock prices using a min-heap and processing buy instructions.
//

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read number of instructions
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Initialize min-heap with sufficient capacity
        minHeap stockHeap = new minHeap(n);

        int day = 0; // Track current day

        // Process each instruction
        for (int i = 0; i < n; i++) {
            day++;
            String line = scanner.nextLine();
            String[] parts = line.split(" ");

            int instructionType = Integer.parseInt(parts[0]);

            if (instructionType == 1) {
                // Adds new stock
                String stockName = parts[1];
                int price = Integer.parseInt(parts[2]);
                stockHeap.insert(stockName, price);

            } else if (instructionType == 2) {
                //  Updates stock price
                String stockName = parts[1];
                int newPrice = Integer.parseInt(parts[2]);
                stockHeap.updatePrice(stockName, newPrice);

            } else if (instructionType == 3) {
                // Buys stock with minimum price
                Stock boughtStock = stockHeap.deleteMin();
                if (boughtStock != null) {
                    System.out.println(boughtStock.name + " " + day);
                }
            }
        }

        scanner.close();
    }
}
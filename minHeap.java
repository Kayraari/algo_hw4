//
// Title: MinHeap class for Stock Management
// Author: Kayra Arı-Elçin Karagül
// ID: 10001507-10885319050
// Section: 4
// Assignment: 4
// Description: This class implements a min-heap data structure to manage stocks
//              based on their prices. Supports insert, delete, and update operations.
//

public class minHeap {
    Stock[] heap;
    int size;

    // Constructor: Initializes heap with given capacity
    minHeap(int capacity) {
        heap = new Stock[capacity];
        size = 0;
    }

    //
    // Summary: Inserts a new stock into the heap
    // Precondition: name is a String and price is an integer
    // Postcondition: Stock is added to heap and heap property is maintained
    //
    void insert(String name, int price) {
        Stock s = new Stock(name, price);
        heap[size] = s;
        int current = size;
        size++;

        // Bubble up to maintain heap property
        while (current > 0) {
            int parent = (current - 1) / 2;
            if (heap[parent].price <= heap[current].price)
                break;
            swap(current, parent);
            current = parent;
        }
    }

    //
    // Summary: Removes and returns the stock with minimum price
    // Precondition: Heap is not empty
    // Postcondition: Minimum stock is removed and heap property is maintained
    //
    Stock deleteMin() {
        if (size == 0) return null;

        Stock min = heap[0];
        heap[0] = heap[size - 1];
        size--;

        heapifyDown(0);
        return min;
    }

    //
    // Summary: Updates the price of a stock by name
    // Precondition: name is a String and newPrice is an integer
    // Postcondition: Stock price is updated and heap property is maintained
    //
    public void updatePrice(String name, int newPrice) {
        // Linear search to find stock
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (heap[i].name.equals(name)) {
                index = i;
                break;
            }
        }

        if (index == -1) return; // Stock not found

        int oldPrice = heap[index].price;
        heap[index].price = newPrice;

        // Restore heap property based on price change
        if (newPrice > oldPrice) {
            heapifyDown(index);
        } else if (newPrice < oldPrice) {
            heapifyUp(index);
        }
    }

    //
    // Summary: Maintains heap property by moving element down
    // Precondition: i is a valid index in heap
    // Postcondition: Heap property is restored from index i downwards
    //
    void heapifyDown(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            // Find smallest among parent, left child, and right child
            if (left < size && heap[left].price < heap[smallest].price)
                smallest = left;

            if (right < size && heap[right].price < heap[smallest].price)
                smallest = right;

            if (smallest == i)
                break;

            swap(i, smallest);
            i = smallest;
        }
    }

    //
    // Summary: Maintains heap property by moving element up
    // Precondition: index is a valid index in heap
    // Postcondition: Heap property is restored from index upwards
    //
    void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (heap[index].price < heap[parent].price) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    //
    // Summary: Swaps two elements in the heap
    // Precondition: a and b are valid indices
    // Postcondition: Elements at positions a and b are swapped
    //
    void swap(int a, int b) {
        Stock temp = heap[a];
        heap[a] = heap[b];
        heap[b] = temp;
    }
}
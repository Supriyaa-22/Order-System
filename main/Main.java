package main;

import controller.OrderQueue;
import controller.OrderProcessor;
import view.OrderGUI;

public class Main {
    public static void main(String[] args) {
        OrderQueue queue = new OrderQueue();
        OrderProcessor processor = new OrderProcessor(queue);
        processor.start(); // start background thread
        new OrderGUI(queue); // launch GUI
    }
}

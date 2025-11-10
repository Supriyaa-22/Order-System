package controller;

import model.Order;
import db.DBHandler;

public class OrderProcessor extends Thread {
    private final OrderQueue orderQueue;

    public OrderProcessor(OrderQueue orderQueue) {
        this.orderQueue = orderQueue;
       
    }


    @Override
    public void run() {
        while (true) {
            Order order = orderQueue.getNextOrder();
            System.out.println("Processing: " + order);


            try {
                Thread.sleep(3000); // simulate processing
                DBHandler.saveOrder(order);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

package controller;

import model.Order;
import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {
	
    private final Queue<Order> queue = new LinkedList<>();

    public synchronized void addOrder(Order order) {
        queue.offer(order);
        notify(); // notify processor thread
    }

    public synchronized Order getNextOrder() {
        while (queue.isEmpty()) {
            try { wait(); } catch (InterruptedException e) { e.printStackTrace(); }
        }
        return queue.poll();
    }

    public synchronized boolean isEmpty() {
        return queue.isEmpty();
    }
}

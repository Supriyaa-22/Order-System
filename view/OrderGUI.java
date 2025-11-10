package view;

import controller.OrderQueue;
import model.Order;

import javax.swing.*;
import java.awt.*;

public class OrderGUI {
    private final OrderQueue orderQueue;

    public OrderGUI(OrderQueue orderQueue) {
        this.orderQueue = orderQueue;
        createUI();
    }

    private void createUI() {
        JFrame frame = new JFrame("Order Queue System");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField nameField = new JTextField(15);
        JTextField itemField = new JTextField(15);
        JButton orderBtn = new JButton("Place Order");

        JTextArea queueArea = new JTextArea();
        queueArea.setEditable(false);

        orderBtn.addActionListener(e -> {
            String name = nameField.getText();
            String item = itemField.getText();
            if (!name.isEmpty() && !item.isEmpty()) {
                Order order = new Order(name, item);
                orderQueue.addOrder(order);
                queueArea.append(order + "\n");
                nameField.setText("");
                itemField.setText("");
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Item:"));
        panel.add(itemField);
        panel.add(orderBtn);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(queueArea), BorderLayout.CENTER);
        frame.setVisible(true);
    }
}

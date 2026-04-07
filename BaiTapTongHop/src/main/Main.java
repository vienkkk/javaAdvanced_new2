package main;

import entity.OrderDetail;
import service.OrderService;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Runnable task = () -> {
            OrderService service = new OrderService();

            List<OrderDetail> list = new ArrayList<>();
            list.add(new OrderDetail(1, 1));

            service.placeOrder(1, list);
        };

        for (int i = 0; i < 50; i++) {
            new Thread(task).start();
        }
    }
}
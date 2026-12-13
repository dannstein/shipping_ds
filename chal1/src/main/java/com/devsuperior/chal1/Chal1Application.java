package com.devsuperior.chal1;

import com.devsuperior.chal1.entities.Order;
import com.devsuperior.chal1.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class Chal1Application implements CommandLineRunner {

	@Autowired
	private OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(Chal1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		int code = 1309;
		double basic = 95.90;
		double discount = 0.0;

		Order order = new Order(code, basic, discount);

		double total = orderService.total(order);

		System.out.println("Pedido código " + order.getCode());
		System.out.println("Valor total: R$ " + total);
	}
}

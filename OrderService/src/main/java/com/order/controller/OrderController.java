package com.order.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.order.model.BookOrder;
import com.order.model.CreateOrderRequest;
import com.order.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	private final OrderService service;

	public OrderController(OrderService service) {
		this.service = service;
	}

	@GetMapping("/getOrders")
	public List<BookOrder> all() {
		return service.getAll();
	}

	@PostMapping("/create")
	public ResponseEntity<?> create(@RequestBody CreateOrderRequest req) {
		try {
			BookOrder saved = service.placeOrder(req);
			return ResponseEntity.status(HttpStatus.CREATED).body(saved);
		} catch (IllegalStateException ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
	}
}

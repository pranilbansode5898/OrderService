package com.order.service;


import java.awt.print.Book;
import java.util.List;

import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.order.model.BookDTO;
import com.order.model.BookOrder;
import com.order.model.CreateOrderRequest;
import com.order.repo.OrderRepo;

@Service
public class OrderService {
    private final OrderRepo repo;
    private final RestTemplate restTemplate;

    public OrderService(OrderRepo repo, RestTemplate restTemplate){
        this.repo = repo;
        this.restTemplate = restTemplate;
         
    }

    public List<BookOrder> getAll(){ return repo.findAll(); }

    public BookOrder placeOrder(CreateOrderRequest req){
        // 1. Validate user
        String userUrl = "http://USERSERVICE/users/{id}";
        ResponseEntity<User> userResp = restTemplate.getForEntity(userUrl, User.class, req.getUserId());
        if (!userResp.getStatusCode().is2xxSuccessful() || userResp.getBody() == null) {
            throw new IllegalStateException("User not found");
        }

        String bookUrl = "http://BOOK-SERVICE/books/{id}";
        ResponseEntity<BookDTO> bookResp =
                restTemplate.getForEntity(bookUrl, BookDTO.class, req.getBookId());

        if (!bookResp.getStatusCode().is2xxSuccessful() || bookResp.getBody() == null) {
            throw new IllegalStateException("Book not found");
        }

        BookDTO book = bookResp.getBody();

        if (book.getStock() < req.getQty()) {
            throw new IllegalStateException("Insufficient stock");
        }
        // 3. Decrease stock
        String decrease = "http://book-service/books/{id}/decrease?qty={qty}";
        restTemplate.postForEntity(decrease, null, Void.class, req.getBookId(), req.getQty());

        // 4. Save order
        BookOrder order = new BookOrder();
        
        order.setUserId(req.getUserId());
        order.setBookId(req.getBookId());
        order.setQty(req.getQty());
        order.setPriceAtOrder(book.getPrice());
        return repo.save(order);
    }
}

package com.order.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.order.model.BookOrder;

public interface OrderRepo extends JpaRepository<BookOrder, Long> {

}

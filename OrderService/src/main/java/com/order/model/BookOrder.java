package com.order.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="orders")
public class BookOrder {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column
	private Long userId;
	
	@Column
	private Long bookId;
	
	@Column
	private Integer qty;
	
	@Column
	private Double priceAtOrder;
	
	@Column
	private LocalDateTime createdAt = LocalDateTime.now();
	// getters/setters
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getBookId() {
		return bookId;
	}
	public void setBookId(Long bookId) {
		this.bookId = bookId;
	}
	public Integer getQty() {
		return qty;
	}
	public void setQty(Integer qty) {
		this.qty = qty;
	}
	public Double getPriceAtOrder() {
		return priceAtOrder;
	}
	public void setPriceAtOrder(Double priceAtOrder) {
		this.priceAtOrder = priceAtOrder;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public BookOrder(Long id, Long userId, Long bookId, Integer qty, Double priceAtOrder, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.userId = userId;
		this.bookId = bookId;
		this.qty = qty;
		this.priceAtOrder = priceAtOrder;
		this.createdAt = createdAt;
	}
	
	
	public BookOrder() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "BookOrder [id=" + id + ", userId=" + userId + ", bookId=" + bookId + ", qty=" + qty + ", priceAtOrder="
				+ priceAtOrder + ", createdAt=" + createdAt + "]";
	}
	
	
}


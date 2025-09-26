package com.order.model;

//import jakarta.persistence.Entity;


public class CreateOrderRequest {
	
    private Long userId;
    private Long bookId;
    private Integer qty;
    // getters/setters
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
	public CreateOrderRequest(Long userId, Long bookId, Integer qty) {
		super();
		this.userId = userId;
		this.bookId = bookId;
		this.qty = qty;
	}
    
    
}


package com.example.railway.request;

import java.time.LocalDateTime;



public class BookingRequest {

	private Long bookingId;
	private Long customer;
    private Long train;
    private LocalDateTime timetable;
    private int numberOfSeats;
    private LocalDateTime bookingDate;
    private double totalAmount;
	public Long getBookingId() {
		return bookingId;
	}
	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
	}
	public Long getCustomer() {
		return customer;
	}
	public void setCustomer(Long customer) {
		this.customer = customer;
	}
	public Long getTrain() {
		return train;
	}
	public void setTrain(Long train) {
		this.train = train;
	}
	public LocalDateTime getTimetable() {
		return timetable;
	}
	public void setTimetable(LocalDateTime timetable) {
		this.timetable = timetable;
	}
	public int getNumberOfSeats() {
		return numberOfSeats;
	}
	public void setNumberOfSeats(int numberOfSeats) {
		this.numberOfSeats = numberOfSeats;
	}
	public LocalDateTime getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	@Override
	public String toString() {
		return "BookingRequest [bookingId=" + bookingId + ", customer=" + customer + ", train=" + train + ", timetable="
				+ timetable + ", numberOfSeats=" + numberOfSeats + ", bookingDate=" + bookingDate + ", totalAmount="
				+ totalAmount + "]";
	}
    
    
}

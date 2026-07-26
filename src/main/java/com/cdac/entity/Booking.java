package com.cdac.entity;
import jakarta.persistence.*;


@Entity
@Table(name = "booking")
public class Booking {

	@Id
	@Column(name = "booking_id")
	private Integer bookingId;
	
	@Column(name = "customer_name", nullable = false, length = 100)
	private String customerName;
	
	@Column(name = "mobile_number", nullable = false, length = 10)
	private String mobileNumber;
	
	@Column(name = "movie_id", nullable = false)
	private Integer movieId;
	
	@Column(name = "no_of_tickets", nullable = false)
	private Integer noOfTickets;
	
	@Column(name = "total_amount", nullable = false)
	private Double totalAmount;
	
	@Transient 
	private String movieName;
	@Transient
	private String theatreName;
	
	public Booking() {}

	public Integer getBookingId() {
		return bookingId;
	}

	public void setBookingId(Integer bookingId) {
		this.bookingId = bookingId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public Integer getMovieId() {
		return movieId;
	}

	public void setMovieId(Integer movieId) {
		this.movieId = movieId;
	}

	public Integer getNoOfTickets() {
		return noOfTickets;
	}

	public void setNoOfTickets(Integer noOfTickets) {
		this.noOfTickets = noOfTickets;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public String getTheatreName() {
		return theatreName;
	}

	public void setTheatreName(String theatreName) {
		this.theatreName = theatreName;
	}
	
	
}

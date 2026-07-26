package com.cdac.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "movie")
public class Movie {
	
	@Id
	@Column(name = "movie_id")
	private Integer movieId;
	
	@Column(name = "movie_name", nullable = false, length = 100)
	private String movieName;
	
	@Column(name = "theatre_name", nullable = false, length = 100)
	private String theatreName;
	
	@Column(name  = "showTime", nullable = false, length = 20)
	private String showTime;
	
	@Column(name = "ticket_price", nullable = false)
	private Double ticketPrice;

	public Movie() {
	}

	public Movie(Integer movieId, String movieName, String theatreName, String showTime, Double ticketPrice) {
		this.movieId = movieId;
		this.movieName = movieName;
		this.theatreName = theatreName;
		this.showTime = showTime;
		this.ticketPrice = ticketPrice;
	}

	public Integer getMovieId() {
		return movieId;
	}

	public void setMovieId(Integer movieId) {
		this.movieId = movieId;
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

	public String getShowTime() {
		return showTime;
	}

	public void setShowTime(String showTime) {
		this.showTime = showTime;
	}

	public Double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(Double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}
	
	
	
	
}

package com.cdac.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cdac.entity.Booking;
import com.cdac.entity.Movie;
import com.cdac.repository.BookingRepository;
import com.cdac.repository.MovieRepository;

@Controller
public class MovieController {

	@Autowired
	private MovieRepository movieRepository;

	@Autowired
	private BookingRepository bookingRepository;

	@GetMapping("/")
	public String home() {
		return "home";
	}

	@GetMapping("/movies")
	public String viewMovies(Model model) {
		List<Movie> movieList = movieRepository.findAll();
		model.addAttribute("movieList", movieList);
		return "home";   
	}

	@GetMapping("/booking")
	public String showBookingForm(Model model) {
		List<Movie> movieList = movieRepository.findAll();
		model.addAttribute("movieList", movieList);
		model.addAttribute("booking", new Booking());
		return "booking";
	}

	@PostMapping("/saveBooking")
	public String saveBooking(@ModelAttribute Booking booking, Model model) {

	    Movie movie = movieRepository.findById(booking.getMovieId()).orElse(null);

	    if (movie == null) {
	        model.addAttribute("errorMessage", "Invalid Movie Id selected.");
	        return showBookingForm(model);
	    }

	    booking.setTotalAmount(booking.getNoOfTickets() * movie.getTicketPrice());
	    bookingRepository.save(booking);

	    model.addAttribute("movieName", movie.getMovieName());
	    model.addAttribute("totalAmount", booking.getTotalAmount());
	    model.addAttribute("booking", booking);
	    return "success";
	}

	@GetMapping("/bookedTickets")
	public String viewBookedTickets(Model model) {
	    List<Booking> bookingList = bookingRepository.findAll();

	    for (Booking b : bookingList) {
	        movieRepository.findById(b.getMovieId()).ifPresent(movie -> {
	            b.setMovieName(movie.getMovieName());
	            b.setTheatreName(movie.getTheatreName());
	        });
	    }

	    model.addAttribute("bookingList", bookingList);
	    return "bookedtickets";
	}

	@GetMapping("/cancelBooking/{id}")
	public String cancelBooking(@PathVariable("id") Integer bookingId) {
	    bookingRepository.deleteById(bookingId);
	    return "redirect:/bookedTickets";
	}
}
package com.cdac.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

}

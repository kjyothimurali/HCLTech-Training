package com.cvr.moviesongapp.repository;

import com.cvr.moviesongapp.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
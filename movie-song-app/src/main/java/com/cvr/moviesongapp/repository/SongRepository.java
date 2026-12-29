package com.cvr.moviesongapp.repository;

import com.cvr.moviesongapp.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SongRepository extends JpaRepository<Song, Long> {

    List<Song> findByMovieId(Long movieId);
}
package com.cvr.moviesongapp.service;

import com.cvr.moviesongapp.entity.Movie;
import com.cvr.moviesongapp.entity.Song;
import com.cvr.moviesongapp.repository.MovieRepository;
import com.cvr.moviesongapp.repository.SongRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class SongService {

    private final SongRepository songRepository;
    private final MovieRepository movieRepository;

    public SongService(SongRepository songRepository, MovieRepository movieRepository) {
        this.songRepository = songRepository;
        this.movieRepository = movieRepository;
    }

    public Song create(Song song) {
        Movie movie = resolveMovie(song);
        song.setMovie(movie);
        return songRepository.save(song);
    }

    @Transactional(readOnly = true)
    public List<Song> findAll(Long movieId) {
        if (movieId != null) {
            return songRepository.findByMovieId(movieId);
        }
        return songRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Song findById(Long id) {
        return songRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Song not found: " + id));
    }

    public Song update(Long id, Song updatedData) {
        Song existing = findById(id);
        Movie movie = resolveMovie(updatedData);

        existing.setTitle(updatedData.getTitle());
        existing.setSinger(updatedData.getSinger());
        existing.setMusicDirector(updatedData.getMusicDirector());
        existing.setDurationSeconds(updatedData.getDurationSeconds());
        existing.setMovie(movie);

        return existing;
    }

    public void delete(Long id) {
        Song song = findById(id);
        songRepository.delete(song);
    }

    private Movie resolveMovie(Song song) {
        if (song.getMovie() == null || song.getMovie().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Movie id is required");
        }
        Long movieId = song.getMovie().getId();
        return movieRepository.findById(movieId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found: " + movieId));
    }
}
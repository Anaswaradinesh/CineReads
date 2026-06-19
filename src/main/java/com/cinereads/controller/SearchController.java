package com.cinereads.controller;

import com.cinereads.dto.BookDTO;
import com.cinereads.dto.MovieDTO;
import com.cinereads.service.GoogleBooksService;
import com.cinereads.service.TmdbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "http://localhost:3000")
public class SearchController {

    @Autowired
    private TmdbService tmdbService;

    @Autowired
    private GoogleBooksService googleBooksService;

    @GetMapping("/movies")
    public ResponseEntity<List<MovieDTO>> searchMovies(@RequestParam String query) {
        return ResponseEntity.ok(tmdbService.searchMovies(query));
    }

    @GetMapping("/books")
    public ResponseEntity<List<BookDTO>> searchBooks(@RequestParam String query) {
        return ResponseEntity.ok(googleBooksService.searchBooks(query));
    }
}

package com.cinereads.service;

import com.cinereads.dto.MovieDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class TmdbService {

    @Value("${tmdb.api.key}")
    private String apiKey;

    @Value("${tmdb.api.base-url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<MovieDTO> searchMovies(String query) {
        String url = baseUrl + "/search/movie?api_key=" + apiKey + "&query=" + query;
        Map response = restTemplate.getForObject(url, Map.class);
        List<Map> results = (List<Map>) response.get("results");
        return results.stream()
                .map(this::mapToMovieDTO)
                .toList();
    }

    private MovieDTO mapToMovieDTO(Map map) {
        MovieDTO dto = new MovieDTO();
        dto.setId(((Number) map.get("id")).longValue());
        dto.setTitle((String) map.get("title"));
        dto.setOverview((String) map.get("overview"));
        dto.setPosterPath((String) map.get("poster_path"));
        dto.setReleaseDate((String) map.get("release_date"));
        dto.setVoteAverage(map.get("vote_average") != null ? ((Number) map.get("vote_average")).doubleValue() : null);
        return dto;
    }
}
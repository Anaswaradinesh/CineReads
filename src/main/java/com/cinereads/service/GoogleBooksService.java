package com.cinereads.service;

import com.cinereads.dto.BookDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class GoogleBooksService {

    @Value("${google.books.api.key}")
    private String apiKey;

    @Value("${google.books.api.base-url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<BookDTO> searchBooks(String query) {
        String url = baseUrl + "/volumes?q=" + query + "&key=" + apiKey;
        Map response = restTemplate.getForObject(url, Map.class);
        List<Map> items = (List<Map>) response.get("items");
        return items.stream()
                .map(this::mapToBookDTO)
                .toList();
    }

    private BookDTO mapToBookDTO(Map map) {
        BookDTO dto = new BookDTO();
        dto.setId((String) map.get("id"));

        Map volumeInfo = (Map) map.get("volumeInfo");
        if (volumeInfo != null) {
            BookDTO.VolumeInfo vi = new BookDTO.VolumeInfo();
            vi.setTitle((String) volumeInfo.get("title"));
            vi.setAuthors((List<String>) volumeInfo.get("authors"));
            vi.setDescription((String) volumeInfo.get("description"));
            vi.setPublishedDate((String) volumeInfo.get("publishedDate"));

            Map imageLinks = (Map) volumeInfo.get("imageLinks");
            if (imageLinks != null) {
                BookDTO.VolumeInfo.ImageLinks il = new BookDTO.VolumeInfo.ImageLinks();
                il.setThumbnail((String) imageLinks.get("thumbnail"));
                vi.setImageLinks(il);
            }
            dto.setVolumeInfo(vi);
        }
        return dto;
    }
}
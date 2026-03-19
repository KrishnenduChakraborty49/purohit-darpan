package com.purohitdarpan.scripture.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.purohitdarpan.scripture.entity.Scripture;
import com.purohitdarpan.scripture.repository.ScriptureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class WikisourceFetcherService {

    private final WebClient.Builder webClientBuilder;
    private final ScriptureRepository scriptureRepository;
    private final ObjectMapper objectMapper = new ObjectMapper(); // Use concrete mapper

    public String fetchAndSaveMahabharat(String wikiPageTitle, String sectionName) {
        // Use explaintext=1 to get clean Bengali text
        // Updated URL with redirect support
        // Inside WikisourceFetcherService.java
        String url = "https://bn.wikisource.org/w/api.php?action=query&prop=extracts&explaintext=1&format=json&redirects=1&titles=" + wikiPageTitle;

        try {
            // Step 1: Fetch as String to avoid Jackson 3 Abstract Type error
            String responseBody = webClientBuilder.build()
                    .get()
                    .uri(url)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
            // PASTE THE DEBUG LINE HERE
            System.out.println("DEBUG - Wikisource Response: " + responseBody);
            // Step 2: Manually parse the JSON
            JsonNode root = objectMapper.readTree(responseBody);
            JsonNode pages = root.path("query").path("pages");

            // Step 3: Handle the dynamic Page ID key from Wikisource
            if (pages.isMissingNode() || pages.isEmpty()) {
                return "Error: Page not found on Wikisource.";
            }

            // Get the first element regardless of the ID key
            JsonNode pageNode = pages.elements().next();
            String content = pageNode.path("extract").asText();

            if (content.isEmpty()) {
                return "Error: Content is empty for " + sectionName;
            }

            // Step 4: Save to your MySQL database
            Scripture scripture = Scripture.builder()
                    .title("Mahabharat")
                    .category("Itihasa")
                    .originalText(content)
                    .explanation("Imported from Bengali Wikisource: " + sectionName)
                    .createdAt(LocalDateTime.now())
                    .build();

            scriptureRepository.save(scripture);
            return "Successfully saved " + sectionName + " to the database.";

        } catch (Exception e) {
            return "Failed to import: " + e.getMessage();
        }
    }
}
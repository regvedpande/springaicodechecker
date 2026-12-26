package com.example.codechecker.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@Service
public class CodeCheckerService {
    private final WebClient webClient;
    private final String apiKey;
    private final String modelName;

    public CodeCheckerService(WebClient webClient,
                              @Value("${GEMINI_API_KEY:}") String apiKey,
                              @Value("${GEMINI_MODEL:gemini-2.0-flash}") String modelName) {
        this.webClient = webClient;
        this.apiKey = apiKey;
        this.modelName = modelName;
    }

    public Mono<String> analyzeCode(String code) {
        if (code == null || code.isBlank()) {
            return Mono.just("No code provided!");
        }
        if (code.length() > 20000) {
            return Mono.just("Code snippet is too long. Limit: 20,000 characters.");
        }
        if (apiKey.isBlank()) {
            return Mono.just("Configure GEMINI_API_KEY to enable live AI analysis.");
        }
        Map<String, Object> body = Map.of("contents", List.of(Map.of("parts",
                List.of(Map.of("text", "Review this code snippet for possible defects and improvements. Explain uncertainty and do not execute the code:\n" + code)))));

        return webClient.post()
                .uri("/models/{model}:generateContent", modelName)
                .header("x-goog-api-key", apiKey)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .timeout(Duration.ofSeconds(30))
                .map(response -> {
                    JsonNode parts = response.path("candidates").path(0).path("content").path("parts");
                    StringBuilder output = new StringBuilder();
                    for (JsonNode part : parts) {
                        if (part.path("text").isTextual()) {
                            if (!output.isEmpty()) output.append("\n");
                            output.append(part.path("text").asText());
                        }
                    }
                    return output.isEmpty() ? "No analysis text was returned." : output.toString();
                })
                .onErrorReturn("AI analysis could not be completed. Check the model configuration and try again.");
    }

    /**
     * Real-time analysis stream using SSE.
     * For demonstration, this method simulates processing by splitting the code into lines.
     */
    public Flux<ServerSentEvent<String>> analyzeCodeStream(String code) {
        if (code == null || code.trim().isEmpty()) {
            return Flux.just(ServerSentEvent.builder("No code provided!").build());
        }

        String[] lines = code.split("\n");

        // Process each line with a delay, and check for errors using a naive approach.
        return Flux.fromArray(lines)
                .delayElements(Duration.ofSeconds(1))
                .flatMap(this::checkLine)
                .concatWith(Flux.just(
                        ServerSentEvent.<String>builder()
                                .event("complete")
                                .data("Analysis complete!")
                                .build()
                ));
    }

    /**
     * Naively checks a single line for the keyword "error".
     * If found, emits both an "error" event and a "fix" event; otherwise, emits a "line" event.
     */
    private Flux<ServerSentEvent<String>> checkLine(String line) {
        if (line.toLowerCase().contains("error")) {
            return Flux.just(
                    ServerSentEvent.<String>builder()
                            .event("error")
                            .data("Error found in line: " + line)
                            .build(),
                    ServerSentEvent.<String>builder()
                            .event("fix")
                            .data("Suggested fix: remove or handle 'error' in this line.")
                            .build()
            );
        } else {
            return Flux.just(
                    ServerSentEvent.<String>builder()
                            .event("line")
                            .data("Analyzing line: " + line)
                            .build()
            );
        }
    }
}

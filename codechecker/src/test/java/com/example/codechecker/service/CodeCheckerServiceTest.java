package com.example.codechecker.service;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

class CodeCheckerServiceTest {
    private CodeCheckerService service(String key, HttpStatus status, String body) {
        WebClient client = WebClient.builder().baseUrl("https://example.invalid")
                .exchangeFunction(request -> {
                    assertEquals("POST", request.method().name());
                    assertEquals(key, request.headers().getFirst("x-goog-api-key"));
                    assertFalse(request.url().toString().contains("key="));
                    return Mono.just(ClientResponse.create(status)
                            .header("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                            .body(body).build());
                }).build();
        return new CodeCheckerService(client,key,"test-model");
    }

    @Test void blankInputAndMissingKey() {
        var svc = service("",HttpStatus.OK,"{}");
        assertEquals("No code provided!",svc.analyzeCode(" ").block());
        assertTrue(svc.analyzeCode("int x;").block().contains("GEMINI_API_KEY"));
    }

    @Test void rejectsOversizedInputBeforeRequest() {
        assertTrue(service("",HttpStatus.OK,"{}").analyzeCode("x".repeat(20001)).block().contains("too long"));
    }

    @Test void parsesMultipleTextParts() {
        String payload = """
                {"candidates":[{"content":{"parts":[{"text":"First"},{"text":"Second"}]}}]}
                """;
        assertEquals("First\nSecond",service("test-key",HttpStatus.OK,payload).analyzeCode("int x;").block());
    }

    @Test void handlesUnexpectedShapeAndProviderError() {
        assertTrue(service("test-key",HttpStatus.OK,"{}").analyzeCode("int x;").block().contains("No analysis"));
        assertTrue(service("test-key",HttpStatus.BAD_GATEWAY,"{}").analyzeCode("int x;").block().contains("could not be completed"));
    }

    @Test void boundedHeuristicProducesCompletion() {
        var events = service("",HttpStatus.OK,"{}").analyzeCodeStream("error")
                .collectList().block(Duration.ofSeconds(2));
        assertNotNull(events);
        assertEquals("finding",events.getFirst().event());
        assertEquals("complete",events.getLast().event());
    }
}

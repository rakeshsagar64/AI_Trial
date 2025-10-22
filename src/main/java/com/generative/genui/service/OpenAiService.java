package com.generative.genui.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
public class OpenAiService {

    private final WebClient webClient;

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url}")
    private String apiUrl;

    public OpenAiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://api.openai.com/v1").build();
    }

    public String getStructuredData(String userInput) {
        String systemPrompt = "You are a helpful assistant extracting structured info about cars from user input. " +
                "Always respond ONLY in compact JSON format with the fields: color, make, model, year. " +
                "Do not explain anything. Respond only with valid JSON.";

        String userPrompt = createCarExtractionPrompt(userInput);

        Map<String, Object> requestBody = Map.of(
                "model", "openai/gpt-3.5-turbo",
                "messages", List.of(
                        Map.of("role", "system", "content", systemPrompt),
                        Map.of("role", "user", "content", userPrompt)
                ),
                "temperature", 0.0
        );

        return webClient.post()
                .uri("https://openrouter.ai/api/v1/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                // Optional: Add Referer if OpenRouter requires it for your API key
                //.header("HTTP-Referer", "https://yourdomain.com")
                //.header("X-Title", "YourAppName or Request Description")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> {
                    var choices = (List<Map<String, Object>>) response.get("choices");
                    if (choices != null && !choices.isEmpty()) {
                        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                        return (String) message.get("content");
                    }
                    return null;
                })
                .block();
    }

    public String createCarExtractionPrompt(String userInput) {
        return """
    You are an assistant that extracts structured information from user input.

    Task: Extract details about cars mentioned in the input text.

    Return your answer ONLY as a JSON object with the following fields:
    - color (string)
    - make (string)
    - model (string)
    - year (integer, if present)
    - missingFields (any of the above fields are not present as comma separated string)

    Do NOT include any explanations, only return the JSON.

    Input: "%s"

    Output:
    """.formatted(userInput);
    }

}

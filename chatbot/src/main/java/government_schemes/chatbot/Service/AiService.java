package government_schemes.chatbot.Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AiService {

	private final WebClient webClient;
	
	 @Value("${openai.api.key}")
	    private String apiKey;

	    @Value("${openai.api.url}")
	    private String apiUrl;
	    
	    public AiService(WebClient.Builder builder) {
	        this.webClient = builder.build();
	    }
	    
	    public String getAiResponse(String userMessage, String language) {
	        try {
	            Map<String, Object> requestBody = Map.of(
	                    "model", "gpt-3.5-turbo",
	                    "messages", new Object[]{
	                            Map.of("role", "system",
	                                   "content", "You are a helpful assistant that ONLY answers about Tamil Nadu Government Schemes."),
	                            Map.of("role", "user",
	                                   "content", userMessage)
	                    }
	            );

	            Map<String, Object> response = webClient.post()
	                    .uri(apiUrl)
	                    .header("Authorization", "Bearer " + apiKey)
	                    .header("Content-Type", "application/json")
	                    .bodyValue(requestBody)
	                    .retrieve()
	                    .bodyToMono(Map.class)
	                    .block();

	            if (response != null) {
	                var choices = (java.util.List<Map<String, Object>>) response.get("choices");
	                if (choices != null && !choices.isEmpty()) {
	                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
	                    return (String) message.get("content");
	                }
	            }
	            return "🤖 (AI) Sorry, I couldn’t generate a response.";
	        } catch (Exception e) {
	            return "⚠️ Error calling AI: " + e.getMessage();
	        }
	    }
	
}

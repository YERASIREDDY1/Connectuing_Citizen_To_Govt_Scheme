package government_schemes.chatbot.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import government_schemes.chatbot.Dto.chatRequest;
import government_schemes.chatbot.Dto.chatResponse;
import government_schemes.chatbot.Entity.Scheme;
import government_schemes.chatbot.Repository.ChatbotRepository;

@Service
public class ChatService {

    @Autowired
    private ChatbotRepository repository;

    public chatResponse processMessage(chatRequest request) {
        String userMessage = request.getMessage();

        if ("restart".equalsIgnoreCase(userMessage.trim())) {
            return new chatResponse(
                "Chat restarted. Please ask about Tamil Nadu government schemes.",
                false
            );
        }

        List<Scheme> results = repository.findByUsernameContainingIgnoreCase(userMessage);

        if (!results.isEmpty()) {
            Scheme scheme = results.get(0); // pick first match for now
            String reply = "📌 Scheme: " + scheme.getUsername() + "\n"
                    + "Description: " + scheme.getDescription() + "\n"
                    + "Eligibility: " + scheme.getEligibility() + "\n"
                    + "Benefits: " + scheme.getBenefits() + "\n"
                    + "Application: " + scheme.getApplicationProcess();
            return new chatResponse(reply, true);
        }

        String aiReply = callAI(userMessage, request.getLanuage());
        return new chatResponse(aiReply, false);
    }

    private String callAI(String userMessage, String language) {
        return "🤖 (AI Response) Sorry, I couldn’t find this scheme in my database. "
             + "But here’s what I know about: " + userMessage;
    }
}

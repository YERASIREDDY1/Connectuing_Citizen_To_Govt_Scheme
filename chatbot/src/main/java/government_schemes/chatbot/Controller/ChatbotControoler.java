package government_schemes.chatbot.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import government_schemes.chatbot.Dto.chatRequest;
import government_schemes.chatbot.Dto.chatResponse;
import government_schemes.chatbot.Service.ChatService;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "*") 
public class ChatbotControoler {

	@Autowired
	private ChatService service;
	
	@PostMapping
	public chatResponse  respone(@RequestBody chatRequest request ) {
		return service.processMessage(request);
	}
	
}

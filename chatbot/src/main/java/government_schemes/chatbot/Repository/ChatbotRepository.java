package government_schemes.chatbot.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import government_schemes.chatbot.Entity.Scheme;

public interface ChatbotRepository extends JpaRepository<Scheme, Integer> {

	List<Scheme> findByLanguage(String language);
	List<Scheme> findByUsernameContainingIgnoreCase(String username);

}

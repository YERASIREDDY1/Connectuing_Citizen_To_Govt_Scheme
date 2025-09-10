package government_schemes.chatbot.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import government_schemes.chatbot.Entity.Scheme;
import government_schemes.chatbot.Repository.ChatbotRepository;

@Service
public class SchemeService {

	@Autowired
    private ChatbotRepository repository;

	public List<Scheme> getAllSchemes() {
        return repository.findAll();
    }

    public Optional<Scheme> getSchemeById(int id) {
        return repository.findById(id);
    }

    public Scheme addScheme(Scheme scheme) {
        return repository.save(scheme);
    }

    public Scheme updateScheme(int id, Scheme schemeDetails) {
        return repository.findById(id).map(s -> {
            s.setUsername(schemeDetails.getUsername());
            s.setDescription(schemeDetails.getDescription());
            s.setEligibility(schemeDetails.getEligibility());
            s.setBenefits(schemeDetails.getBenefits());
            s.setApplicationProcess(schemeDetails.getApplicationProcess());
            s.setLanguage(schemeDetails.getLanguage());
            return repository.save(s);
        }).orElse(null);
    }

    public void deleteScheme(int id) {
        repository.deleteById(id);
    }

    public List<Scheme> searchSchemes(String keyword) {
        return repository.findByUsernameContainingIgnoreCase(keyword);
    }
}

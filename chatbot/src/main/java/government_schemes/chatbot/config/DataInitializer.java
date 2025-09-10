package government_schemes.chatbot.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import government_schemes.chatbot.Entity.Scheme;
import government_schemes.chatbot.Repository.ChatbotRepository;

@Configuration
public class DataInitializer {
	 @Bean
	 CommandLineRunner  initDatabase(ChatbotRepository repository) {
	      return args -> {
	          if (repository.count() == 0) {
	             Scheme s1 = new Scheme();
	             s1.setUsername("Education Scholarship");
	             s1.setDescription("Scholarship for students from economically weaker sections.");
	             s1.setEligibility("Annual family income below 2 lakh");
	             s1.setBenefits("Fee reimbursement and monthly stipend");
	             s1.setApplicationProcess("Apply online at tn.gov.in/schemes");
                 s1.setLanguage("EN");
                 repository.save(s1);
	          }
	      };
	  }
}

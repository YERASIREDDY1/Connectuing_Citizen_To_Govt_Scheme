package government_schemes.chatbot.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private UserDetailsService userDetailsService;
	
	@Bean
	public SecurityFilterChain userDefineSecurity(HttpSecurity http) throws Exception{
		http.csrf()
			.disable()
			.authorizeRequests()
			.anyRequest()
			.authenticated()
			.and()
			.httpBasic();// we van use .httpBasic() form httpform request and to test in post man
		return http.build();
	}
	 @Bean
	    public PasswordEncoder passwordEncoder() {
		 return NoOpPasswordEncoder.getInstance();

	    }
	 
	 @Bean
		public AuthenticationProvider authenticationProvider() {
			DaoAuthenticationProvider
			dao=new DaoAuthenticationProvider();
			dao.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
			dao.setUserDetailsService(userDetailsService);
			return dao;
		}
}

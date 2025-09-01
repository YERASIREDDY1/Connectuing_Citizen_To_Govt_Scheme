package government_schemes.chatbot.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import government_schemes.chatbot.Entity.Users;
import government_schemes.chatbot.Repository.UserRepository;

@Service
public class MyUserDetailsService implements UserDetailsService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Users> opt=userRepository.findByUserName(username);
		if(opt.isPresent()) 
			return new MyUserDetails(opt.get());
		else
			throw new UsernameNotFoundException("user not found ");
	}
}

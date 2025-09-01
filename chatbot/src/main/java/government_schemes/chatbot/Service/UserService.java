//package government_schemes.chatbot.Service;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import government_schemes.chatbot.Entity.Users;
//import government_schemes.chatbot.Repository.UserRepository;
//
//@Service
//public class UserService {
//
//	@Autowired
//	private UserRepository userRepository;
//	
//	public Users saveUser(Users users) {
//		return userRepository.save(users); 
//	}
//
//	public List<Users> getAllUsers() {
//		return userRepository.findAll();
//	}
//	
//	
//}
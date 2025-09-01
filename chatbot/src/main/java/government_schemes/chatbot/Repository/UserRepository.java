package government_schemes.chatbot.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import government_schemes.chatbot.Entity.Users;

public interface UserRepository extends JpaRepository<Users, Integer>{

	Optional<Users> findByUserName(String userName);
}

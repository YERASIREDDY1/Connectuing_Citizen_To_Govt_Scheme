package government_schemes.chatbot.Service;

import java.util.Arrays;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import government_schemes.chatbot.Entity.Users;

public class MyUserDetails implements UserDetails {

	@Autowired
private Users users;
	
	public MyUserDetails(Users users) {
		this.users=users;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities(){
		SimpleGrantedAuthority authority=new SimpleGrantedAuthority(users.getRole());
		return Arrays.asList(authority);
	}
	
	@Override
	public String getPassword() {
		return users.getPassword();
	}

	@Override
	public String getUsername() {
		return users.getUserName()	;
	}
}

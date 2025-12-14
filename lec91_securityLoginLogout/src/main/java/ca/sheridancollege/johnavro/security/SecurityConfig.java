package ca.sheridancollege.johnavro.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public InMemoryUserDetailsManager userDetailsService(PasswordEncoder passwordEncoder) {
	UserDetails user = User.withUsername("frank@frank.com")
	.password(passwordEncoder.encode("1234"))
	.roles("USER")
	.build();
	UserDetails admin = User.withUsername("Gurleen.kaur2@sheridancollege.ca")
	.password(passwordEncoder.encode("1234"))
	.roles("USER","ADMIN")
	.build();
	return new InMemoryUserDetailsManager(user, admin);
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	http.authorizeHttpRequests()
	.anyRequest().authenticated()
	.and()
	.formLogin();
	return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	PasswordEncoder encoder =
	PasswordEncoderFactories.createDelegatingPasswordEncoder();
	return encoder;
	}


}

/* Annotation visual Explanation
 * [ Your Spring Boot Application ]
   |
   |  @Configuration
   |  +------------------+
   |  | SecurityConfig  | <---- Contains your custom security settings
   |  +------------------+
   |         |
   |         | @EnableWebSecurity
   |         V
   +-----------------------------------+
   | Spring Security Autoconfiguration |
   +-----------------------------------+
          |
          |  Activates web security, sets up filters, etc.
          V
   +-----------------------------------+
   |   Protected Web Application      |
   +-----------------------------------+ 
 * 
 */

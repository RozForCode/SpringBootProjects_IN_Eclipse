package ca.sheridancollege.johnavro.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Autowired
	private LoggingAccessDeniedHandler accessDeniedHandler;
	@Bean
	public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
	UserDetails user = User.withUsername("navro@sheridancollege.ca")
	.password(passwordEncoder.encode("1234"))
	.roles("USER")
	.build();
	UserDetails guest = User.withUsername("guest@guest.com")
	.password(passwordEncoder.encode("password"))
	.roles("GUEST")
	.build();
	return new InMemoryUserDetailsManager(user, guest);
	}               
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	http.authorizeHttpRequests()
	.requestMatchers("/secure/**").hasRole("USER")
	.requestMatchers("/", "/js/**", "/css/**", "/images/**", "/permission-denied").permitAll()
	.requestMatchers("/**").denyAll()
	.and().formLogin() // defaultSuccessfulUrl assist below from Leo!
	.loginPage("/login").loginProcessingUrl("/login").defaultSuccessUrl("/secure", true).permitAll()
	.and().exceptionHandling().accessDeniedHandler(accessDeniedHandler)
	.and().logout()
	.invalidateHttpSession(true).clearAuthentication(true)
	.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll();
	return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
	PasswordEncoder encoder = NoOpPasswordEncoder.getInstance();
	return encoder;
	}

}

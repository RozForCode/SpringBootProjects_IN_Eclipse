package ca.sheridancollege.johnavro.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Autowired
	private UserDetailsService userDetailsService;
	@Autowired
	private LoggingAccessDeniedHandler accessDeniedHandler;
//	@Bean
//	public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
//	UserDetails user = User.withUsername("navro@sheridancollege.ca")
//	.password(passwordEncoder.encode("1234"))
//	.roles("USER")
//	.build();
//	UserDetails guest = User.withUsername("guest@guest.com")
//	.password(passwordEncoder.encode("password"))
//	.roles("GUEST")
//	.build();
//	return new InMemoryUserDetailsManager(user, guest);
//	}               
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//	http.authorizeHttpRequests()
//	.requestMatchers("/secure/**").hasRole("USER")
//	.requestMatchers("/", "/js/**", "/css/**", "/images/**", "/permission-denied").permitAll()
//	.requestMatchers("/**").denyAll()
//	.and().formLogin() // defaultSuccessfulUrl assist below from Leo!
//	.loginPage("/login").loginProcessingUrl("/login").defaultSuccessUrl("/secure", true).permitAll()
//	.and().exceptionHandling().accessDeniedHandler(accessDeniedHandler)
//	.and().logout()
//	.invalidateHttpSession(true).clearAuthentication(true)
//	.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll();
//	return http.build();
//	}
	@Bean
	public SecurityFilterChain securityfilterChain(HttpSecurity http, HandlerMappingIntrospector introspector) throws Exception
	{
	MvcRequestMatcher.Builder mvc = new MvcRequestMatcher.Builder(introspector);
	return 
			http.authorizeHttpRequests(authorize -> authorize
	.requestMatchers(mvc.pattern("/secure/**")).hasRole("USER")
	.requestMatchers(mvc.pattern("/")).permitAll()
	.requestMatchers(mvc.pattern("/js/**")).permitAll()
	.requestMatchers(mvc.pattern("/css/**")).permitAll()
	.requestMatchers(mvc.pattern("/images/**")).permitAll()
	.requestMatchers(AntPathRequestMatcher.antMatcher(HttpMethod.POST, "/register")).permitAll()
	.requestMatchers(AntPathRequestMatcher.antMatcher(HttpMethod.GET, "/register")).permitAll()
	.requestMatchers(mvc.pattern("/permission-denied")).permitAll()
	
	// not when using sql database
	.requestMatchers(AntPathRequestMatcher.antMatcher("/h2-console/**")).permitAll()
	.requestMatchers(mvc.pattern("/**")).denyAll()
	)
			
	.csrf(csrf -> csrf.ignoringRequestMatchers(AntPathRequestMatcher.antMatcher("/h2-console/**")).disable())
	.headers(headers -> headers.frameOptions(FrameOptionsConfig::disable))// to access h2 for full functionality
	.formLogin(form -> form.loginPage("/login").permitAll())
	.exceptionHandling(exception -> exception.accessDeniedPage("/permission-denied"))
	.logout(logout -> logout.permitAll())
	.build();
	}

	
	
	@Bean
	public PasswordEncoder encoder() {
	return new BCryptPasswordEncoder();
	}


}



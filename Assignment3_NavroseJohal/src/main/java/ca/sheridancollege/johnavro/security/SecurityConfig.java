package ca.sheridancollege.johnavro.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private UserDetailsService userDetailsService;
//	@Autowired
//	private LogginAccessDeniedHandler accessDeniedHandler;
	
	
	// old filter
//	@Bean
//	public SecurityFilterChain securityfilterChain(HttpSecurity http, HandlerMappingIntrospector introspector) throws Exception
//	{
//	MvcRequestMatcher.Builder mvc = new MvcRequestMatcher.Builder(introspector);
//	return http.authorizeHttpRequests(authorize -> authorize
//	.requestMatchers(mvc.pattern("/secure/**")).hasRole("USER")
//	.requestMatchers(mvc.pattern("/")).permitAll()
//	.requestMatchers(mvc.pattern("/js/**")).permitAll()
//	.requestMatchers(mvc.pattern("/css/**")).permitAll()
//	.requestMatchers(mvc.pattern("/images/**")).permitAll()
//	.requestMatchers(AntPathRequestMatcher.antMatcher(HttpMethod.POST, "/register")).permitAll()
//	.requestMatchers(AntPathRequestMatcher.antMatcher(HttpMethod.GET, "/register")).permitAll()
//	// api security
//	.requestMatchers(mvc.pattern("/api/v1/Books")).permitAll()
////	.requestMatchers(AntPathRequestMatcher.antMatcher(HttpMethod.POST, "/api/v1/Books")).permitAll()
////	.requestMatchers(AntPathRequestMatcher.antMatcher(HttpMethod.PUT, "/api/v1/Books")).permitAll() // Allow PUT
////	.requestMatchers(AntPathRequestMatcher.antMatcher(HttpMethod.DELETE, "/api/v1/Books")).permitAll() // Allow DELETE
//	.requestMatchers(mvc.pattern("/permission-denied")).permitAll()
//	
////	// not when using sql database
////	.requestMatchers(AntPathRequestMatcher.antMatcher("/h2-console/**")).permitAll()
//	// using sql
//	
//	.requestMatchers(mvc.pattern("/**")).denyAll()
//	)
//	.csrf(csrf -> csrf.disable()) 
//	.headers(headers -> headers.frameOptions(FrameOptionsConfig::disable))// to access h2 for full functionality
//	.formLogin(form -> form.loginPage("/login").permitAll())
//	.exceptionHandling(exception -> exception.accessDeniedPage("/permission-denied"))
//	.logout(logout -> logout.permitAll())
//	.build();
//	}
	// old filter end
	// for session - .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	
	//api filter
	@Bean
	public SecurityFilterChain apiFilterChain(HttpSecurity http, HandlerMappingIntrospector introspector) throws Exception {
	    MvcRequestMatcher.Builder mvc = new MvcRequestMatcher.Builder(introspector);
	    return http
	        .securityMatcher("/api/**")
	        .authorizeHttpRequests(authorize -> authorize
	            .requestMatchers(mvc.pattern("/api/v1/Books")).permitAll()
	            .requestMatchers(mvc.pattern("/api/v1/Books/**")).permitAll()
	            .anyRequest().denyAll()
	        )
	        .csrf(csrf -> csrf.disable())
	        .build();
	}

	@Bean
	public SecurityFilterChain webFilterChain(HttpSecurity http, HandlerMappingIntrospector introspector) throws Exception {
	    MvcRequestMatcher.Builder mvc = new MvcRequestMatcher.Builder(introspector);
	    return http
	        .authorizeHttpRequests(authorize -> authorize
	            .requestMatchers(mvc.pattern("/secure/**")).hasRole("USER")
	            .requestMatchers(mvc.pattern("/")).permitAll()
	            .requestMatchers(mvc.pattern("/js/**")).permitAll()
	            .requestMatchers(mvc.pattern("/css/**")).permitAll()
	            .requestMatchers(mvc.pattern("/images/**")).permitAll()
	            .requestMatchers(mvc.pattern("/fragments/**")).permitAll()
	            .requestMatchers(mvc.pattern(HttpMethod.POST, "/register")).permitAll()
	            .requestMatchers(mvc.pattern(HttpMethod.GET, "/register")).permitAll()
	            .requestMatchers(mvc.pattern("/permission-denied")).permitAll()
	            .requestMatchers(mvc.pattern(HttpMethod.POST, "/permission-denied")).permitAll()
	            .requestMatchers(mvc.pattern("/getBook/**")).permitAll()
	            .requestMatchers(mvc.pattern("/**")).denyAll()
	        )
	        .csrf(csrf -> csrf.disable())
	        .headers(headers -> headers.frameOptions(FrameOptionsConfig::disable))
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

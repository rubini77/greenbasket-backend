package com.hcl.ecommerce.config;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.hcl.ecommerce.entity.AppRole;
import com.hcl.ecommerce.entity.User;
import com.hcl.ecommerce.repository.UserRepository;
import com.hcl.ecommerce.security.AuthEntryPointJwt;
import com.hcl.ecommerce.security.AuthTokenFilter;
import com.hcl.ecommerce.security.service.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

	@Autowired
	UserDetailsServiceImpl userDetailsService;

	@Autowired
	private AuthEntryPointJwt unauthorizedHandler;

	@Bean
	public AuthTokenFilter authenticationJwtTokenFilter() {
		return new AuthTokenFilter();
	}

	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(userDetailsService);
		authProvider.setPasswordEncoder(passwordEncoder());
		return authProvider;
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
		return authConfig.getAuthenticationManager();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler))
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> 
				auth.requestMatchers("/api/auth/**").permitAll()
						.requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()//important
						.requestMatchers("/ecommerce/v3/api-docs/**").permitAll()
						.requestMatchers("/h2-console/**").permitAll()
						
						.requestMatchers("/api/auth/signin","/api/auth/signup").permitAll()
						.requestMatchers("/api/public/get-all-products").permitAll()
						.requestMatchers("/api/public/get-product-image/**").permitAll()
						.requestMatchers("/api/public/get-product/**").permitAll()
						.requestMatchers("/api/public/hello").permitAll()
						.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
						
//						 // ADD THESE CART ENDPOINTS TO PERMIT ALL OR SPECIFIC ROLES
//	                    .requestMatchers(HttpMethod.POST, "/api/public/create-cart").hasRole("USER")
	                    .requestMatchers(HttpMethod.GET, "/api/public/get-cart-by-user/**").permitAll()
//	                    .requestMatchers(HttpMethod.GET, "/api/public/get-cart/**").hasAnyRole("USER", "ADMIN")
//	                    .requestMatchers(HttpMethod.GET, "/api/public/get-all-carts").hasRole("ADMIN")
//	                    .requestMatchers(HttpMethod.DELETE, "/api/public/delete-cart/**").hasRole("USER")
	                    
	                    // CART ITEM ENDPOINTS
//	                    .requestMatchers(HttpMethod.POST, "/api/public/add-cart-item/**").hasRole("USER")
//	                    .requestMatchers(HttpMethod.GET, "/api/public/get-cart-items/**").hasAnyRole("USER", "ADMIN")
//	                    .requestMatchers(HttpMethod.PUT, "/api/public/update-product-qty/**").hasRole("USER")
//	                    .requestMatchers(HttpMethod.PUT, "/api/public/update-product/**").hasRole("USER")
//	                    .requestMatchers(HttpMethod.DELETE, "/api/public/delete-product/**").hasRole("USER")
//	                    .requestMatchers(HttpMethod.DELETE, "/api/public/clear-cart/**").hasRole("USER")
	                    
	                    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
	                    
	                 // In WebSecurityConfig.java - Add these order endpoints
//	                    .requestMatchers(HttpMethod.POST, "/api/public/order/**").hasRole("USER")
//	                    .requestMatchers(HttpMethod.GET, "/api/public/orders/user").hasRole("USER")
//	                    .requestMatchers(HttpMethod.GET, "/api/public/orders/all").hasRole("ADMIN")
//	                    .requestMatchers(HttpMethod.GET, "/api/public/orders/**").hasAnyRole("USER", "ADMIN")
//	                    .requestMatchers(HttpMethod.PUT, "/api/public/orders/**/status").hasRole("ADMIN")
//	                    .requestMatchers(HttpMethod.PUT, "/api/public/orders/**/cancel").hasRole("USER")
//	                    
//	                    .requestMatchers(HttpMethod.POST, "/public/order/**").hasRole("USER")
//	                    .requestMatchers(HttpMethod.GET, "/public/orders/user").hasRole("USER") 
//	                    .requestMatchers(HttpMethod.GET, "/public/orders/all").hasRole("ADMIN")
//	                    .requestMatchers(HttpMethod.PUT, "/public/orders/**/status").hasRole("ADMIN")
	                    
	                    .requestMatchers("/api/payments/stripe/create-checkout-session/**").hasRole("USER")
	                    .requestMatchers("/api/payments/stripe/create/**").hasRole("USER")
	                    .requestMatchers("/public/order-with-payment/**").hasRole("USER")
	                    
	                    
						.requestMatchers("/api/admin/**").hasRole("ADMIN") 
//						.requestMatchers("/api/public/**").hasRole("USER")
						.requestMatchers("api/payments").hasRole("USER")
						.requestMatchers("/swagger-ui/index.html").permitAll()
						.requestMatchers("/ecommerce/swagger-ui.html").permitAll()
						.requestMatchers("/public/get-all-products").permitAll()
						.requestMatchers("/api/stock/random/**").permitAll()
						.anyRequest().authenticated());

		http.authenticationProvider(authenticationProvider());
		http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);
		http.headers(headers -> headers.frameOptions(frameOptions -> frameOptions.sameOrigin()));
		http.cors(cors -> cors.configurationSource(corsConfigurationSource()));

		return http.build();
	}

	@Bean
	public WebSecurityCustomizer webSecurityCustomizer() {
	    return web -> web.ignoring().requestMatchers(
	        "/v3/api-docs/**",
	        "/swagger-ui/**",
	        "/swagger-ui.html",
	        "/swagger-resources/**",
	        "/webjars/**",
	        "/configuration/ui",
	        "/configuration/security"
	    );
	}

	@Bean
	public CommandLineRunner initDefaultAdmin(UserRepository usersRepository, PasswordEncoder passwordEncoder) {
	    return args -> {
	        if (!usersRepository.existsByUserName("admin")) {
	            User admin = new User();
	            admin.setUserName("admin");
	            admin.setEmail("admin@example.com");
	            admin.setPassword(passwordEncoder.encode("adminPass"));
	            
	            // Assign ADMIN role
	            Set<AppRole> roles = new HashSet<>();
	            roles.add(AppRole.ROLE_ADMIN);
	            admin.setRoles(roles);

	            usersRepository.save(admin);
	            System.out.println("Default ADMIN user created: admin / adminPass");
	        } else {
	            System.out.println("Admin user already exists. Skipping creation.");
	        }
	    };
	}
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//	    http.cors().and().csrf().disable();
//	    return http.build();
//	}

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration config = new CorsConfiguration();
		config.setAllowedOriginPatterns(Arrays.asList("http://localhost:3000","http://localhost:8080")); // ✅ React app only

		config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
    config.setAllowedHeaders(Arrays.asList("*"));
    config.setExposedHeaders(Arrays.asList("Authorization", "Content-Type"));
    config.setAllowCredentials(true);

		
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", config);
	
		return source;
	}
// 
//	@Bean
//	public CorsConfigurationSource corsConfigurationSource() {
//	    CorsConfiguration config = new CorsConfiguration();
//	    
//	    // Allow API Gateway origin
//	    config.setAllowedOrigins(Arrays.asList("http://localhost:8080", "http://localhost:3000"));
//	    
//	    config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
//	    config.setAllowedHeaders(Arrays.asList("*")); // Allow all headers temporarily
//	    config.setExposedHeaders(Arrays.asList("Authorization", "Content-Type"));
//	    config.setAllowCredentials(true);
//	    config.setMaxAge(3600L);
//	    
//	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//	    source.registerCorsConfiguration("/**", config);
//	    
//	    return source;
//	}

}

/*
 * @Configuration
 * 
 * @EnableWebSecurity //@EnableMethodSecurity public class SecurityConfig {
 * 
 * @Autowired //private JWTFilter jwtFilter; private AuthTokenFilter
 * authTokenFilter;
 * 
 * @Autowired private UserDetailsServiceImpl userDetailsServiceImpl;
 * 
 * @Bean public SecurityFilterChain filterChain(HttpSecurity http) throws
 * Exception { http .csrf() .disable() .authorizeHttpRequests()
 * .requestMatchers(AppConstants.PUBLIC_URLS).permitAll()
 * .requestMatchers(AppConstants.USER_URLS).hasAnyAuthority("USER", "ADMIN")
 * .requestMatchers(AppConstants.ADMIN_URLS).hasAuthority("ADMIN") .anyRequest()
 * .authenticated() .and() .exceptionHandling().authenticationEntryPoint(
 * (request, response, authException) ->
 * response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized"))
 * .and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.
 * STATELESS);
 * 
 * http.addFilterBefore(authTokenFilter,
 * UsernamePasswordAuthenticationFilter.class);
 * 
 * http.authenticationProvider(daoAuthenticationProvider());
 * 
 * DefaultSecurityFilterChain defaultSecurityFilterChain = http.build();
 * 
 * return defaultSecurityFilterChain; }
 * 
 * @Bean public DaoAuthenticationProvider daoAuthenticationProvider() {
 * DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
 * 
 * provider.setUserDetailsService(userDetailsServiceImpl);
 * provider.setPasswordEncoder(passwordEncoder());
 * 
 * return provider; }
 * 
 * @Bean public PasswordEncoder passwordEncoder() { return new
 * BCryptPasswordEncoder(); }
 * 
 * @Bean public AuthenticationManager
 * authenticationManager(AuthenticationConfiguration configuration) throws
 * Exception { return configuration.getAuthenticationManager(); } }
 * 
 */
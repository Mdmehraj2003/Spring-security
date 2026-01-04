package com.pw.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	@Autowired
	DataSource dataSource;
	
	@Bean
	public SecurityFilterChain securityFilterChain (HttpSecurity http) {
		
		http.authorizeHttpRequests(authorizeRequests  -> {
		authorizeRequests.requestMatchers("/admin/**").hasRole("ADMIN");
		authorizeRequests.requestMatchers("/user/**").hasAnyRole("USER","ADMIN");
		
		authorizeRequests.anyRequest().authenticated();
		});
		
		http.httpBasic(Customizer.withDefaults());
		return http.build();
			
		}
	
	@Bean
	public UserDetailsService userDetailsService() {

	    JdbcUserDetailsManager manager =
	            new JdbcUserDetailsManager(dataSource);

	    if (!manager.userExists("user1")) {
	        manager.createUser(
	                User.withUsername("user1")
	                        .password(passwordEncoder().encode("password1"))
	                        .roles("USER")
	                        .build()
	        );
	    }

	    if (!manager.userExists("user2")) {
	        manager.createUser(
	                User.withUsername("user2")
	                        .password(passwordEncoder().encode("password2"))
	                        .roles("USER")
	                        .build()
	        );
	    }

	    if (!manager.userExists("admin")) {
	        manager.createUser(
	                User.withUsername("admin")
	                        .password(passwordEncoder().encode("admin123"))
	                        .roles("ADMIN")
	                        .build()
	        );
	    }

	    return manager;
	}

	
	@Bean
	public PasswordEncoder  passwordEncoder () {
		
		return new BCryptPasswordEncoder();
		
	}
	}
	

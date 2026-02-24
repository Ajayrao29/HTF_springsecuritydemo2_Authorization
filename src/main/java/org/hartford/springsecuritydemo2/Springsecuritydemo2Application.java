package org.hartford.springsecuritydemo2;

import org.hartford.springsecuritydemo2.dao.MyUserDaoImpl;
import org.hartford.springsecuritydemo2.service.MyUserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
@EnableWebSecurity
public class Springsecuritydemo2Application {

    public static void main(String[] args) {
        SpringApplication.run(Springsecuritydemo2Application.class, args);
    }

//    @Bean
//    public SecurityFilterChain mySecurityFilterChain(HttpSecurity http){
//        http.authorizeHttpRequests(
//                (auth)->auth
//                        .requestMatchers("/hello/all").permitAll()
//                        .requestMatchers("/hello/admin").hasRole("ADMIN")
//                        .requestMatchers("/hello/user").hasRole("USER")
//                        .anyRequest().authenticated())
//                .formLogin(Customizer.withDefaults());
//            return http.build();
//
//    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        return new MyUserService(passwordEncoder);
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}







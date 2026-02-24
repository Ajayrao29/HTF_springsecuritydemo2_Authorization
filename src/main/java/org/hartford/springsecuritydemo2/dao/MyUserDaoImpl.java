package org.hartford.springsecuritydemo2.dao;

import org.hartford.springsecuritydemo2.model.MyUser;
import org.hartford.springsecuritydemo2.repository.MyUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class MyUserDaoImpl {
    private final MyUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    public MyUserDaoImpl(MyUserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        
        if (userRepository.findByUsername("Sachin").isEmpty()) {
            MyUser user = new MyUser("Sachin", passwordEncoder.encode("ilovejava"));
            userRepository.save(user);
        }
    }
    
    public MyUser findByUname(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}



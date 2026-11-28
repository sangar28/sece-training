package com.example.day4_springSecurity;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        String encodedPassword = new BCryptPasswordEncoder(12).encode("1234");

        if("sangar".equals(username))
        {
            return User.withUsername("sangar")
                    .password(encodedPassword)
                    .roles("USER")
                    .build();
        }
       throw new UsernameNotFoundException("userName Not Found " + username);
    }
}

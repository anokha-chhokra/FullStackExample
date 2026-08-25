package com.fullstack.FullStack.service;

import com.fullstack.FullStack.domain.AppUser;
import com.fullstack.FullStack.domain.AppUserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private final AppUserRepository appUserRepository;

    public UserDetailsServiceImpl(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<AppUser> appUser = appUserRepository.findByUsername(username);

        User.UserBuilder userBuilder = null;
        if (appUser.isPresent()) {
            AppUser currentUser = appUser.get();
            userBuilder = org.springframework.security.core.userdetails
                    .User.withUsername(username);
            userBuilder.password(currentUser.getPassword());
            userBuilder.roles(currentUser.getRole());
        }
        else {
            throw new UsernameNotFoundException("Username not found");
        }
        return userBuilder.build();
    }
}

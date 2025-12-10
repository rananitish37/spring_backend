package com.fresco.ecommerce.config;



import com.fresco.ecommerce.models.UserInfo;
import com.fresco.ecommerce.repository.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
// Import required Annotations and implement the  business logics
public class UserInfoUserDetailsService implements UserDetailsService {

    @Autowired
    private UserInfoRepository repository;

//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        UserInfo userInfo =  repository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found!"));
//
//        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
//        String encodedPass = encoder.encode(userInfo.getPassword());
//
//        userInfo.setPassword(encodedPass);
//
//        return new UserInfoUserDetails(userInfo);
//    }
@Override
public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    UserInfo userInfo = repository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found!"));
    // DO NOT encode here; password is already encoded in DB
    return new UserInfoUserDetails(userInfo);
}
}
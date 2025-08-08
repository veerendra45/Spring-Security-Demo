package com.example.DemoSecurity.Service;

import com.example.DemoSecurity.Model.UserPrincipel;
import com.example.DemoSecurity.Model.Users;
import com.example.DemoSecurity.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class myUserDetailService implements UserDetailsService {
    @Autowired
    private UserRepo repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = repo.findByUsername(username);

        if(user == null){
            System.out.println("User details not found");
            throw new UsernameNotFoundException("user not found");
        }

        return new UserPrincipel(user);
    }
}

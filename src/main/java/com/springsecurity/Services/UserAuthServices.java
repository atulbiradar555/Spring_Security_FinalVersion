package com.springsecurity.Services;

import com.springsecurity.ErrorBean.CustomException;
import com.springsecurity.Model.User11;
import com.springsecurity.Repo.User11Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserAuthServices implements UserDetailsService {

  @Autowired
    User11Repo user11Repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User11 user11=user11Repo.findByUser11Name(username);
        if(user11==null)
        {
            throw new UsernameNotFoundException("Invalid UserName Please Try with Correct username");
//            throw new CustomException("Invalid UserName Please Try with Correct username");
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String encodedPass = encoder.encode(user11.getUser11Password());
        user11.setUser11Password(encodedPass);
        return user11;
    }
}

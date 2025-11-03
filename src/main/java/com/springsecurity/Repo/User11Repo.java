package com.springsecurity.Repo;

import com.springsecurity.Model.User11;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface User11Repo extends JpaRepository<User11,Integer> {



    User11 findByUser11Name(String username);
}
//must h ye
package com.ozprime.lk.manager.repository;

import com.ozprime.lk.manager.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(User user){
        String sql = " INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
        return 2 ;
    }
}

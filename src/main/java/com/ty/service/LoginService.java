
package com.ty.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ty.entity.user;
import com.ty.repository.UserRepository;

@Service
public class LoginService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public user login(String email, String password) {

        user u = repository.findByEmail(email);

        if (u == null || u.getPassword() == null) {
            return null;
        }

        String storedPassword = u.getPassword();

        if (storedPassword.startsWith("$2a$")
                || storedPassword.startsWith("$2b$")
                || storedPassword.startsWith("$2y$")) {

            if (passwordEncoder.matches(password, storedPassword)) {
                return u;
            }

        } else if (storedPassword.equals(password)) {

            u.setPassword(passwordEncoder.encode(password));
            repository.save(u);

            return u;
        }

        return null;
    }
}

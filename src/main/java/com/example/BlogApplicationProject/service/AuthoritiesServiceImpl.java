package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Authorities;
import com.example.BlogApplicationProject.exception.custom.ResourceNotFoundException;
import com.example.BlogApplicationProject.repository.AuthoritiesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthoritiesServiceImpl implements AuthoritiesService {

    private final AuthoritiesRepository authoritiesRepository;

    @Autowired
    public AuthoritiesServiceImpl(AuthoritiesRepository authoritiesRepository) {
        this.authoritiesRepository = authoritiesRepository;
    }

    public Authorities getAuthorityById(int authorityId) {
        return authoritiesRepository.findById(authorityId).orElseThrow(
                () -> new ResourceNotFoundException("Authority not found" + authorityId)
        );
    }
}

package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.dao.RoleRepository;
import com.example.demo.model.Role;
@Component
public class DataInitializer implements CommandLineRunner {

	 private final RoleRepository roleRepository;

	    public DataInitializer(RoleRepository roleRepository) {
	        this.roleRepository = roleRepository;
	    }

	    @Override
	    public void run(String... args) throws Exception {
	        if (roleRepository.findAll().isEmpty()) {
	            roleRepository.save(new Role(null, "ROLE_USER"));
	            roleRepository.save(new Role(null, "ROLE_MODERATOR"));
	            roleRepository.save(new Role(null, "ROLE_ADMIN"));
	        }
	    }
}

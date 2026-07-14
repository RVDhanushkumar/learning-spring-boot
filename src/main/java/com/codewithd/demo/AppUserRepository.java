package com.codewithd.demo;

import org.springframework.data.jpa.repository.JpaRepository;

// findAll(), findById(), etc. come free from JpaRepository — no code needed.
public interface AppUserRepository extends JpaRepository<AppUser, Integer> {
}

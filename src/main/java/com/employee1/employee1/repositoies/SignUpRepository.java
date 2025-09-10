package com.employee1.employee1.repositoies;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee1.employee1.entities.SignUp;

@Repository
public interface SignUpRepository extends JpaRepository<SignUp, Long>{

	  boolean existsByEmail(String email);

	  Optional<SignUp> findByEmail(String email);
}

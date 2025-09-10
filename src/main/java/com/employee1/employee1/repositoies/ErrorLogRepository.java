package com.employee1.employee1.repositoies;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee1.employee1.entities.ErrorLogRepo;

@Repository
public interface ErrorLogRepository extends JpaRepository<ErrorLogRepo, Long> {

}

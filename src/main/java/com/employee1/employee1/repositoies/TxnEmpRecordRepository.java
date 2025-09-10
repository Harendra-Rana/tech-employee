package com.employee1.employee1.repositoies;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee1.employee1.entities.TxnEmpRecordRepo;

@Repository
public interface TxnEmpRecordRepository extends JpaRepository<TxnEmpRecordRepo, Long> {

}

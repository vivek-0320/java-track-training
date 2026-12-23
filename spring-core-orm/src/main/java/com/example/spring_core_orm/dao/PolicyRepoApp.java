package com.example.spring_core_orm.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.spring_core_orm.model.Policy;

import java.util.Optional;

@Repository
public interface PolicyRepoApp extends JpaRepository<Policy, Integer> {

    @Query("SELECT p FROM Policy p WHERE p.policyId = :policyId")
    Optional<Policy> findPolicyById(@Param("policyId") int policyId);

}

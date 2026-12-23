package com.example.spring_rest.repository;

import com.example.spring_rest.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PolicyRepository extends JpaRepository<Policy,Integer> {

    boolean existsById(int id);

    Optional<Policy> getById(int id);
}

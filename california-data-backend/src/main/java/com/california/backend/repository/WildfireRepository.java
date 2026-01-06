package com.california.backend.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.california.backend.model.WildfireData;


@Repository
public interface WildfireRepository extends JpaRepository<WildfireData, Long> {
    
}

package com.example.repository;

import com.example.model.Master;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MasterRepository extends JpaRepository<Master, Long>
{
    Page<Master> findByNameContaining(String name, Pageable pageable);
}

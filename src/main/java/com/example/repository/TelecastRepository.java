package com.example.repository;

import com.example.model.Master;
import com.example.model.Telecast;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelecastRepository extends JpaRepository<Telecast, Long>
{
    Page<Telecast> findByMasterId(Long masterId, Pageable pageable);
}

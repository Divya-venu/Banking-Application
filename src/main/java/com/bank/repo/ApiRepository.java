package com.bank.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.entity.Prompt;



public interface ApiRepository extends JpaRepository<Prompt, Long> {}

package com.example.demo.cooperative.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.cooperative.model.TbCooperative;

public interface CooperativeRepository extends JpaRepository<TbCooperative, Integer> {
}

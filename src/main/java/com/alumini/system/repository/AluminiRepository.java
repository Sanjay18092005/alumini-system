package com.alumini.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alumini.system.model.Alumini;

@Repository
public interface AluminiRepository extends JpaRepository<Alumini, Long> {
}
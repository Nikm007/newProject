package com.springboot.practise.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.practise.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

}

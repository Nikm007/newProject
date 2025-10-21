package com.springboot.practise.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.springboot.practise.dto.StudentDto;
import com.springboot.practise.entity.StudentEntity;
import com.springboot.practise.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public List<StudentDto> getAllStudents() {
        // Fetch entities and map to DTOs
        List<StudentEntity> entities = studentRepository.findAll();
        return entities.stream()
                .map(e -> new StudentDto(e.getName(), e.getId(), e.getEmail()))
                .collect(Collectors.toList());
            
    }

}
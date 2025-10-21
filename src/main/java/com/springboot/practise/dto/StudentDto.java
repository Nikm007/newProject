package com.springboot.practise.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@AllArgsConstructor
public class StudentDto {
    private Long id;
    private String email;



}

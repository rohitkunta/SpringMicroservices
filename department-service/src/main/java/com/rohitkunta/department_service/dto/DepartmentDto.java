package com.rohitkunta.department_service.dto;

import java.util.List;

import com.rohitkunta.department_service.entity.Employee;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DepartmentDto {

    private Long           id;
    private String         name;
    private List<Employee> employees;

}

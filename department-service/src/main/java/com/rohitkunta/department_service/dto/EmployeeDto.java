package com.rohitkunta.department_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Employee Common class for our Microservices architecture
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class EmployeeDto {

    private Long    id;

    private Long    departmentId;

    private String  name;

    private Integer age;

    private String  position;

}

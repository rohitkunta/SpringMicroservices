package com.rohitkunta.department_service.entity;

import java.util.List;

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
/**
 * Annotate w/ @Entity and @Table tags (and others if necessary if it's
 * connected to Persistence through Jpa/Hibernate
 */
public class Department {

    private Long           id;
    private String         name;
    private List<Employee> employees;

}

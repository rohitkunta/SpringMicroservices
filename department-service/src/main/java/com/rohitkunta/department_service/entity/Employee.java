package com.rohitkunta.department_service.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Employee Common class for our Microservices architecture
 *
 * Annotate w/ @Entity and @Table tags if it's connected to Persistence through
 * Jpa/Hibernate
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employee {

    private Long    id;

    private Long    departmentId;

    private String  name;

    private Integer age;

    private String  position;

}

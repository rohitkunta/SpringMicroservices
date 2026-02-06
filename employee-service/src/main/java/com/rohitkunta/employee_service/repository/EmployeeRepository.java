package com.rohitkunta.employee_service.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.rohitkunta.employee_service.dto.EmployeeDto;
import com.rohitkunta.employee_service.entity.Employee;

/**
 * Repository for Department.
 *
 * Would extend JpaRepository<Entity, Primary_key_type> if it were connected to
 * a SQl DB.
 *
 * For now, this will just use a List to represent the DB.
 */
@Repository
public class EmployeeRepository {

    /**
     * This is our makeshift persistence for this architecture
     */
    private final List<Employee> employees = new ArrayList<Employee>();

    /**
     * Saves a new department to persistence
     *
     * @param dep
     *            the department Dto to save
     * @return the entity saved
     */
    public Employee save ( final EmployeeDto emp ) {

        final Employee empEntity = toEmployee( emp );
        employees.add( empEntity );

        return empEntity;

    }

    /**
     * Finds department in persistence by ID
     *
     * @param id
     *            to find
     * @return the department entity.
     */
    public Employee findById ( final Long id ) {
        return employees.stream().filter( employee -> employee.getId().equals( id ) ).findFirst().orElseThrow();
    }

    /**
     * Gets list of employees in a department
     *
     * @param depId
     *            the departmentId
     * @return the list of employees in a department
     */
    public List<Employee> findByDepartment ( final Long depId ) {
        return employees.stream().filter( employee -> employee.getDepartmentId().equals( depId ) ).toList();
    }

    /**
     * Returns list of all departments
     *
     * @return list of all departments
     */
    public List<Employee> findAll () {
        return employees;
    }

    /**
     * Converts from Dto to Department Entity.
     *
     * @param depDto
     *            the dto to be converted from
     * @return the entity created
     */
    private Employee toEmployee ( final EmployeeDto empDto ) {
        final Employee emp = new Employee();

        emp.setId( empDto.getId() );
        emp.setName( empDto.getName() );
        emp.setDepartmentId( empDto.getDepartmentId() );
        emp.setAge( empDto.getAge() );
        emp.setPosition( empDto.getPosition() );

        return emp;
    }

}

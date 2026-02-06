package com.rohitkunta.department_service.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.rohitkunta.department_service.dto.DepartmentDto;
import com.rohitkunta.department_service.entity.Department;

/**
 * Repository for Department.
 *
 * Would extend JpaRepository<Entity, Primary_key_type> if it were connected to
 * a SQl DB.
 *
 * For now, this will just use a List to represent the DB.
 */
@Repository
public class DepartmentRepository {

    /**
     * This is our makeshift persistence for this architecture
     */
    private final List<Department> departments = new ArrayList<Department>();

    /**
     * Saves a new department to persistence
     *
     * @param dep
     *            the department Dto to save
     * @return the entity saved
     */
    public Department save ( final DepartmentDto dep ) {

        final Department depEntity = toDepartment( dep );
        departments.add( depEntity );

        return depEntity;

    }

    /**
     * Finds department in persistence by ID
     *
     * @param id
     *            to find
     * @return the department entity.
     */
    public Department findById ( final Long id ) {
        return departments.stream().filter( department -> department.getId().equals( id ) ).findFirst().orElseThrow();
    }

    /**
     * Returns list of all departments
     *
     * @return list of all departments
     */
    public List<Department> findAll () {
        return departments;
    }

    /**
     * Converts from Dto to Department Entity.
     *
     * @param depDto
     *            the dto to be converted from
     * @return the entity created
     */
    private Department toDepartment ( final DepartmentDto depDto ) {
        final Department dep = new Department();

        dep.setId( depDto.getId() );
        dep.setName( depDto.getName() );
        dep.setEmployees( depDto.getEmployees() );

        return dep;
    }

}

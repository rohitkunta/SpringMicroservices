package com.rohitkunta.department_service.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rohitkunta.department_service.client.EmployeeClient;
import com.rohitkunta.department_service.dto.DepartmentDto;
import com.rohitkunta.department_service.entity.Department;
import com.rohitkunta.department_service.repository.DepartmentRepository;

@RestController
@RequestMapping ( "/departments" )
public class DepartmentController {

    @Autowired
    private DepartmentRepository departments;

    @Autowired
    private EmployeeClient       employeeClient;

    /** Logger for the classes */
    private static final Logger  LOGGER = LoggerFactory.getLogger( DepartmentController.class );

    /**
     * Returns list of all Departments. Logs request as well.
     *
     * @return List of Departments, else client error if exception is thrown
     */
    @GetMapping
    public ResponseEntity< ? > getDepartments () {

        try {
            LOGGER.info( "Department find all" );
            return ResponseEntity.ok( departments.findAll() );
        }
        catch ( final Exception e ) {
            return new ResponseEntity<String>( e.getMessage(), HttpStatus.BAD_REQUEST );
        }

    }

    /**
     * Calls the findEmployeeByDepartment endpoint on the EmployeeService
     * through the Employee Client
     *
     * @return the department list with all employees for each department
     *         listed.
     */
    @GetMapping ( "/with-employees" )
    public ResponseEntity< ? > getDepartmentsWithEmployees () {

        try {
            LOGGER.info( "Department find all w/ employees" );
            final List<Department> depts = departments.findAll();
            for ( final Department dept : depts ) {
                dept.setEmployees( employeeClient.getEmployeeByDepartment( dept.getId() ).getBody() );
            }

            return ResponseEntity.ok( depts );
        }
        catch ( final Exception e ) {
            return new ResponseEntity<String>( e.getMessage(), HttpStatus.BAD_REQUEST );
        }

    }

    /**
     * Find and return Department by Id. Logs request with Zipkin as well
     *
     * @return List of Departments, else client error if exception is thrown
     */
    @GetMapping ( "/{id}" )
    public ResponseEntity< ? > getDepartmentById ( @PathVariable ( "id" ) final Long id ) {

        try {
            LOGGER.info( "Department find, id = {}", id );
            return ResponseEntity.ok( departments.findById( id ) );
        }
        catch ( final Exception e ) {
            return new ResponseEntity<String>( e.getMessage(), HttpStatus.BAD_REQUEST );
        }

    }

    /**
     * Creates and saves department in persistence. Logs request w/ zipkin
     *
     * @param depDto
     *            the department info to create the department with
     * @return the Response entity containing status code and Department info
     */
    @PostMapping
    public ResponseEntity< ? > createDepartment ( @RequestBody final DepartmentDto depDto ) {
        try {
            LOGGER.info( "Department save: {}", depDto );
            return ResponseEntity.ok( departments.save( depDto ) );
        }
        catch ( final Exception e ) {
            return new ResponseEntity<String>( e.getMessage(), HttpStatus.BAD_REQUEST );
        }
    }

}

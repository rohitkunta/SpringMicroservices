package com.rohitkunta.employee_service.controller;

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

import com.rohitkunta.employee_service.dto.EmployeeDto;
import com.rohitkunta.employee_service.entity.Employee;
import com.rohitkunta.employee_service.repository.EmployeeRepository;

@RestController
@RequestMapping ( "/employees" )
public class EmployeeController {

    @Autowired
    private EmployeeRepository  employees;

    /** Logger for the classes */
    private static final Logger LOGGER = LoggerFactory.getLogger( EmployeeController.class );

    /**
     * Returns list of all Employees. Logs request as well.
     *
     * @return List of Employees, else client error if exception is thrown
     */
    @GetMapping
    public ResponseEntity< ? > getEmployees () {

        try { // catches exception and returns code
            LOGGER.info( "Employee find all" );
            return ResponseEntity.ok( employees.findAll() );
        }
        catch ( final Exception e ) {
            return new ResponseEntity<String>( e.getMessage(), HttpStatus.BAD_REQUEST );
        }

    }

    /**
     * Find and return Employee by Id. Logs request with Zipkin as well
     *
     * @return List of Employee, else client error if exception is thrown
     */
    @GetMapping ( "/{id}" )
    public ResponseEntity< ? > getEmployeeById ( @PathVariable ( "id" ) final Long id ) {

        try {
            LOGGER.info( "Employee find, id = {}", id );
            return ResponseEntity.ok( employees.findById( id ) );
        }
        catch ( final Exception e ) {
            return new ResponseEntity<String>( e.getMessage(), HttpStatus.BAD_REQUEST );
        }

    }

    @GetMapping ( "/departments/{depId}" )
    public ResponseEntity<List<Employee>> getEmployeeByDepartment ( @PathVariable ( "depId" ) final Long depId ) {
        try {
            LOGGER.info( "Employee find by Department, depId = {}", depId );
            return ResponseEntity.ok( employees.findByDepartment( depId ) );
        }
        catch ( final Exception e ) {
            return null;
        }
    }

    /**
     * Creates and saves employee in persistence. Logs request w/ zipkin
     *
     * @param empDto
     *            the employee info to create the department with
     * @return the Response entity containing status code and Department info
     */
    @PostMapping
    public ResponseEntity< ? > createEmployee ( @RequestBody final EmployeeDto empDto ) {
        try {
            LOGGER.info( "Employee save: {}", empDto );
            return ResponseEntity.ok( employees.save( empDto ) );
        }
        catch ( final Exception e ) {
            return new ResponseEntity<String>( e.getMessage(), HttpStatus.BAD_REQUEST );
        }
    }

}

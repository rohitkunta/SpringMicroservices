package com.rohitkunta.department_service.client;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import com.rohitkunta.department_service.entity.Employee;

/**
 * This EmployeeClient class of HttpExchange will exchange the data between the
 * Employee and Department Service
 *
 * @author Rohit Kunta
 */
@HttpExchange
public interface EmployeeClient {

    /**
     * Exchanges the data from Employee Service's getEmployeeByDepartment
     * endpoint to Department's getDepartmentsWithEmployees endpoint
     *
     * Not just calling the endpoint, we are exchanging the information. so we
     * use the @GetExchange annotation (instead of @GetMapping to denote this).
     *
     * @param depId
     *            the department Id to get employees for
     * @return the ResponseEntity with the List of Employees
     */
    @GetExchange ( "/employees/departments/{depId}" )
    public ResponseEntity<List<Employee>> getEmployeeByDepartment ( @PathVariable ( "depId" ) final Long depId );

}

package com.nt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.Model.Employee;

public interface IEmployeeRepository extends JpaRepository<Employee, Integer> {

}

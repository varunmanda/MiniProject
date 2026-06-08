package com.nt.Service;

import java.util.List;

import com.nt.Model.Employee;

public interface IServiceEmployee {
	
	public List<Employee> getAllEmployees();
	public String registerEmployee(Employee emp);


}

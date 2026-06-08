package com.nt.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Model.Employee;
import com.nt.Repository.IEmployeeRepository;

@Service
public class ServiceEmployeeImpt implements IServiceEmployee {
	
	@Autowired
	private IEmployeeRepository empRepo;

	@Override
	public List<Employee> getAllEmployees() {
		
		return empRepo.findAll();
	}

	@Override
	public String registerEmployee(Employee emp) {
		// TODO Auto-generated method stub
		return "employee is saved with id value:"+empRepo.save(emp).getEmpno();
	}

	
}

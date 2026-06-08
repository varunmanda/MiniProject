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

	@Override
	public Employee getEmployeeByNo(int empno) {
	    Employee emp = empRepo.findById(empno)
	                          .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
	    return emp;
	}

	@Override
	public String UpdateEmployee(Employee emp) {
	    empRepo.save(emp);
	    return "Employee updated successfully with no: " + emp.getEmpno();
	}

	@Override
	public String DeleteEmployeeByid(int empno) {
		empRepo.deleteById(empno);
		return "Employee Deleted";
	}



	
}

package com.nt.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.Model.Employee;
import com.nt.Service.IServiceEmployee;

@Controller
public class EmployeeController {
	
	@Autowired
	private IServiceEmployee empService;
	
	
	@GetMapping("/")
	public String ShowHomePage() {
		return"home";
	}
	
	@GetMapping("/emp_report")
	public String ShowEmployeeReport(Map<String, Object> map) {
		List<Employee> listEmp=empService.getAllEmployees();
		map.put("empList", listEmp);
		System.out.println(listEmp);
		return "show_employee_report";
	}
	
	@GetMapping("/emp_add") // for form launching
	public String showFormForsaveEmployee(@ModelAttribute("emp") Employee emp) {
	//return LVN
	return "register_employee";
	}

	@PostMapping("/emp_add")
	public String saveEmployee(@ModelAttribute("emp") Employee emp,RedirectAttributes attrs) {
	String msg=empService.registerEmployee(emp);

	//keep the result in ModelAttribute
	attrs.addFlashAttribute("resultMsg", msg);
	// return LVN
	return "redirect:emp_report";
	}

}

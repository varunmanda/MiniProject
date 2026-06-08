package com.nt.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
	
	@GetMapping("/emp_data")
	public String ShowEmployee(Map<String, Object> map) {
		List<Employee> listEmp=empService.getAllEmployees();
		map.put("empList", listEmp);
		return "Employee_Data";
	}
	
	@GetMapping("/emp_report")
	public String ShowEmployeeReport(Map<String, Object> map) {
		List<Employee> listEmp=empService.getAllEmployees();
		map.put("empList", listEmp);
		return "show_employee_report";
	}
	
	@GetMapping("/emp_add") // for form launching
	public String showFormForsaveEmployee(@ModelAttribute("emp") Employee emp) {
	//return LVN
	return "register_employee";
	}

	@PostMapping("/emp_add")
	public String saveEmployee(@ModelAttribute("emp") Employee emp,RedirectAttributes attrs,Map<String, Object> map) {
		try {
	String msg=empService.registerEmployee(emp);
	//keep the result in ModelAttribute
	attrs.addFlashAttribute("resultMsg", msg);
	// return LVN
	return "redirect:emp_report";
	}
		catch(Exception e) {
			System.out.println(e.getMessage());
			map.put("errorMsg",e.getMessage());
			return"show_error";
		}
		
	}
	
	@GetMapping("/emp_edit")
	public String showEditEmployeeFoemPage(@RequestParam("no") int no,@ModelAttribute("emp") Employee emp) {
		Employee emp1=empService.getEmployeeByNo(no);
		BeanUtils.copyProperties(emp1, emp);
		return"update_employee";
	}
	
	@PostMapping("/emp_edit")
	public String editEmployee(RedirectAttributes attrs,@ModelAttribute("emp") Employee emp) {
		String msg=empService.UpdateEmployee(emp);
		attrs.addFlashAttribute("resultMsg", msg);
		return"redirect:emp_report";
	}
	
	@GetMapping("/emp_delete")
	public String DeleteEmployee(RedirectAttributes attrs,@RequestParam int no) {
		String msg=empService.DeleteEmployeeByid(no);
		attrs.addAttribute("resultmsg", msg);
		return"redirect:emp_report";
	}
}

package com.sp.app.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sp.app.model.Employee;
import com.sp.app.repository.EmployeeRepository;
import com.sp.app.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	private EmployeeRepository employeeRepository;

	//addEmployee
	@Override
	public Employee saveEmployee(Employee employee) {
		System.out.println("In Service Layer:" + employee);
		Employee dbEmployee = employeeRepository.save(employee);
		return dbEmployee;
	}

	@Override
	public Employee getEmployee(int id) {
		if(employeeRepository.existsById(id))
		{
			Employee dbEmployee = employeeRepository.findById(id).get();
			return dbEmployee;
		}
		return null;
	}

	@Override
	public List<Employee> getAllEmployee() {
		return employeeRepository.findAll();
	}
	
	
	@Override
	public List<Employee> getAllEmployeexml() {
		return employeeRepository.findAll();
	}
	

	@Override
	public String deleteEmployee(int id) {
		String msg = " ";
		
		if(employeeRepository.existsById(id))
		{
			employeeRepository.deleteById(id);
			msg = "Record Deleted Successfully for given id :" + id;
			return msg;
		}
		msg = "Employee is not found for given id :" + id;
		return msg;
	}
	

	@Override
	public Employee updateEmployee(int id, Employee employee) {
		
		if(employeeRepository.existsById(id))
		{
			Employee dbEmployee = employeeRepository.findById(id).get();
			
			dbEmployee.setName(employee.getName());
			dbEmployee.setAddress(employee.getAddress());
			dbEmployee.setDesignation(employee.getDesignation());
			dbEmployee.setSalary(employee.getSalary());
			Employee updatedEmployee = employeeRepository.save(dbEmployee);
			return updatedEmployee;
		}
		return null;
	}
	

	@Override
	public Employee editEmployee(int id, Employee employee) {
		
		if(employeeRepository.existsById(id))
		{
			Employee dbEmployee = employeeRepository.findById(id).get();
			
			if(employee.getName() != null)
			{
				dbEmployee.setName(employee.getName());
			}
			
			if(employee.getAddress() != null)
			{
				dbEmployee.setAddress(employee.getAddress());
			}
			
			if(employee.getDesignation() != null)
			{
				dbEmployee.setDesignation(employee.getDesignation());
			}
			
			if(employee.getSalary() != null)
			{
				dbEmployee.setSalary(employee.getSalary());
			}
			
			Employee editedEmployee = employeeRepository.save(dbEmployee);
			return editedEmployee;
		}
		
		return null;
	}

	
	
	
	
	
	
	

}

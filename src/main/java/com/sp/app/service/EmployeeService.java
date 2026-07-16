package com.sp.app.service;

import java.util.List;
import com.sp.app.model.Employee;

public interface EmployeeService {

  Employee saveEmployee(Employee employee);

  Employee getEmployee(int id);

  List<Employee> getAllEmployee();
  
  List<Employee> getAllEmployeexml();

  String deleteEmployee(int id);

  Employee updateEmployee(int id, Employee employee);

  Employee editEmployee(int id, Employee employee);






}

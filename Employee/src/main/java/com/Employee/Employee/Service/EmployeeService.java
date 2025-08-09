package com.Employee.Employee.Service;

import com.Employee.Employee.Entity.Employee;
import com.Employee.Employee.Repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private  final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployee(){
        return employeeRepository.findAll();
}
   public Employee getById(Long id){
        return employeeRepository.findById(id).
                orElseThrow(() -> new RuntimeException("Employee not found"));
   }

  public Employee updateEmployee(Long id, Employee details){
            Employee employee = getById(id);
            employee.setDepartment(details.getDepartment());
            employee.setName(details.getName());
            employee.setSalary(details.getSalary());

            return employeeRepository.save(employee);
  }

  public void deleteById(Long id){
        employeeRepository.deleteById(id);
  }



}

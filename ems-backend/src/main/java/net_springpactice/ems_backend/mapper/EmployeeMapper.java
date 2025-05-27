package net_springpactice.ems_backend.mapper;

import net_springpactice.ems_backend.dto.EmployeeDTO;
import net_springpactice.ems_backend.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDTO  mapToEmployeeDTO(Employee employee){

        return new EmployeeDTO(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }

    public static Employee mapToEmployee(EmployeeDTO employeeDto){
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}

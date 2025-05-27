package net_springpactice.ems_backend.service;

import net_springpactice.ems_backend.dto.EmployeeDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface EmployeeService {
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO getEmployeeById(Integer employeeId);

    List<EmployeeDTO> getAllEmployees();
}

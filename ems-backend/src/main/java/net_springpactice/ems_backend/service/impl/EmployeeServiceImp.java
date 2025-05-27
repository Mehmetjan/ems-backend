package net_springpactice.ems_backend.service.impl;

import lombok.AllArgsConstructor;
import net_springpactice.ems_backend.dto.EmployeeDTO;
import net_springpactice.ems_backend.entity.Employee;
import net_springpactice.ems_backend.exception.ResourceNotFoundException;
import net_springpactice.ems_backend.mapper.EmployeeMapper;
import net_springpactice.ems_backend.repository.Employeerepository;
import net_springpactice.ems_backend.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImp implements EmployeeService {
    private Employeerepository employeerepository;

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {

        Employee employee= EmployeeMapper.mapToEmployee(employeeDTO);
        Employee savedEmployeee=  employeerepository.save(employee);
        return EmployeeMapper.mapToEmployeeDTO((savedEmployeee));
    }

    @Override
    public EmployeeDTO getEmployeeById(Integer employeeId) {
       Employee employee= employeerepository.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("employee is not exist with given id"+employeeId));
        return EmployeeMapper.mapToEmployeeDTO(employee);
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        List<Employee>  employees= employeerepository.findAll();
        return employees.stream().map((employee)->EmployeeMapper.mapToEmployeeDTO(employee)).collect(Collectors.toList());
    }

    public EmployeeServiceImp(Employeerepository employeerepository) {
        this.employeerepository = employeerepository;
    }
}

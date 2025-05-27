package net_springpactice.ems_backend.controller;

import net_springpactice.ems_backend.dto.EmployeeDTO;
import net_springpactice.ems_backend.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController
{
    private EmployeeService  employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    // buil add Employee rest api
    @PostMapping
    public ResponseEntity<EmployeeDTO>  createEmployee(@RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO savedEployee=employeeService.createEmployee((employeeDTO));
        return new ResponseEntity<>(savedEployee, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<EmployeeDTO>  getEmployeeById(@PathVariable("id") Integer employeeId){
        EmployeeDTO employeeDto = employeeService.getEmployeeById(employeeId);
        return ResponseEntity.ok(employeeDto);
    }

    // Get all employee

    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){
        List<EmployeeDTO> employees =employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

}

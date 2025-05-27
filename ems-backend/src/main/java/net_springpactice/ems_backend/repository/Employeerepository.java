package net_springpactice.ems_backend.repository;

import net_springpactice.ems_backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Employeerepository  extends JpaRepository<Employee, Integer> {

}

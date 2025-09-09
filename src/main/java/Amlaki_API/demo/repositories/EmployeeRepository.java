package Amlaki_API.demo.repositories;

import Amlaki_API.demo.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    @Query("SELECT e FROM Employee e WHERE e.name LIKE %:searchTerm%")
    Employee search(@Param("searchTerm") String searchTerm);
}

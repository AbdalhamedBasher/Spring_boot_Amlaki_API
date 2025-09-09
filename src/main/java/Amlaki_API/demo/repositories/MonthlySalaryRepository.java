package Amlaki_API.demo.repositories;

import Amlaki_API.demo.entities.MonthlySalary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonthlySalaryRepository extends JpaRepository<MonthlySalary, Long> {
}

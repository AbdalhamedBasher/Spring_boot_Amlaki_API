package Amlaki_API.demo.repositories;

import Amlaki_API.demo.entities.Contractor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ContractorRepository extends JpaRepository<Contractor, Long> {
    
    @Query("SELECT c FROM Contractor c")
    Contractor search();
}

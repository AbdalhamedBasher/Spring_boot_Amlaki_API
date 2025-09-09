package Amlaki_API.demo.repositories;

import Amlaki_API.demo.entities.Procurement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProcurementRepository extends JpaRepository<Procurement, Long> {
    
    @Query("SELECT p FROM Procurement p WHERE p.name LIKE %:searchTerm%")
    Procurement search(@Param("searchTerm") String searchTerm);
}

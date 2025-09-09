package Amlaki_API.demo.repositories;

import Amlaki_API.demo.entities.BuildingIncome;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BuildingIncomeRepository extends JpaRepository<BuildingIncome , Long> {
    
    @Query("SELECT bi FROM BuildingIncome bi WHERE bi.renter_name LIKE %:searchTerm%")
    BuildingIncome search(@Param("searchTerm") String searchTerm);
}

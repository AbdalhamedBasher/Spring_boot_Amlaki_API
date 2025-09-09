package Amlaki_API.demo.repositories;

import Amlaki_API.demo.entities.Building;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BuildingRepository extends JpaRepository<Building, Long> {
    
    @Query("SELECT b FROM Building b WHERE b.buildingName LIKE %:searchTerm%")
    Page<Building> searchBuildings(@Param("searchTerm") String searchTerm, Pageable pageable);
}

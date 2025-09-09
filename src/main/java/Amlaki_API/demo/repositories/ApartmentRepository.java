package Amlaki_API.demo.repositories;

import Amlaki_API.demo.entities.Apartment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ApartmentRepository extends JpaRepository<Apartment, Long> {
    
    @Query("SELECT a FROM Apartment a WHERE a.renterName LIKE %:searchTerm% OR a.unitName LIKE %:searchTerm%")
    Page<Apartment> searchApartments(@Param("searchTerm") String searchTerm, Pageable pageable);
}

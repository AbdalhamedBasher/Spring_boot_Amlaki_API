package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.ApartmentDTO;
import Amlaki_API.demo.entities.Apartment;
import Amlaki_API.demo.entities.Building;
import Amlaki_API.demo.repositories.ApartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import Amlaki_API.demo.repositories.BuildingRepository;
import java.util.List;
import java.util.Optional;

@Service
public class ApartmentService {

    @Autowired
    private ApartmentRepository apartmentRepository;
    
    @Autowired
    private BuildingRepository buildingRepository;

    public List<Apartment> getAllApartments(){

        return apartmentRepository.findAll();
    }

    public Optional<Apartment> getApartmentById(Long id){

        return apartmentRepository.findById(id);
    }

    public Page<Apartment> searchApartment(String searchTerm, Pageable pageable){

        return  apartmentRepository.searchApartments(searchTerm,pageable);

    }

    public Apartment createApartment(ApartmentDTO apartmentDto){

        Apartment apartment = new Apartment();
        
        // Set the building relationship
        Building building = buildingRepository.findById(apartmentDto.getBuildingId())
                .orElseThrow(() -> new RuntimeException("Building not found with id: " + apartmentDto.getBuildingId()));
        apartment.setBuilding(building);
        
        apartment.setEndDate(apartmentDto.getEndDate());
        apartment.setUnitName(apartmentDto.getUnitName());
        apartment.setRentValue(apartmentDto.getRentValue());
        apartment.setRenterName(apartmentDto.getRenterName());
        apartment.setStartDate(apartmentDto.getStartDate());

        return apartmentRepository.save(apartment);

    }

    public Apartment updateApartment(ApartmentDTO apartmentDto , Long id){

        Apartment apartment = apartmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + id));

        // Update the building relationship
        Building building = buildingRepository.findById(apartmentDto.getBuildingId())
                .orElseThrow(() -> new RuntimeException("Building not found with id: " + apartmentDto.getBuildingId()));
        apartment.setBuilding(building);
        
        apartment.setEndDate(apartmentDto.getEndDate());
        apartment.setUnitName(apartmentDto.getUnitName());
        apartment.setRentValue(apartmentDto.getRentValue());
        apartment.setRenterName(apartmentDto.getRenterName());
        apartment.setStartDate(apartmentDto.getStartDate());

        return apartmentRepository.save(apartment);

    }

    public void deleteApartment(Long id){
        apartmentRepository.deleteById(id);
    }
}

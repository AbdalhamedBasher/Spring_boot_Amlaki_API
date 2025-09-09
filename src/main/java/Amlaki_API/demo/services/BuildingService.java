package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.BuildingDTO;
import Amlaki_API.demo.repositories.BuildingRepository;
import Amlaki_API.demo.entities.Building;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class BuildingService {

    @Autowired
    private BuildingRepository buildingRepository;

    public List<Building> getAllbuildings(){

        return buildingRepository.findAll();
    }

    public Optional<Building> getBuilding(Long id){

        return buildingRepository.findById(id);
    }

    public Page<Building> search(String searchTerm , Pageable pageable){

        return buildingRepository.searchBuildings(searchTerm , pageable);
    }

    public Building createBuilding(BuildingDTO buildingDTO){


        Building building = new Building();
        building.setBuildingName(buildingDTO.getBuildingName());
        building.setRentingValue(buildingDTO.getBuildingRentingValue());
        building.setPaidValue(buildingDTO.getPaidValue());

        return buildingRepository.save(building);

    }

    public Building updateBuilding( BuildingDTO buildingDTO , Long id){

        Optional<Building> optionalBuilding = buildingRepository.findById(id);
        
        if (optionalBuilding.isPresent()) {
            Building building = optionalBuilding.get();
            building.setBuildingName(buildingDTO.getBuildingName());
            building.setRentingValue(buildingDTO.getBuildingRentingValue());
            building.setPaidValue(buildingDTO.getPaidValue());
            return buildingRepository.save(building);
        } else {
            throw new RuntimeException("Building not found with id: " + id);
        }
    }


    public void delete(Long id) {

        buildingRepository.deleteById(id);
    }
}

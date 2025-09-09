package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.BuildingIncomeDTO;
import Amlaki_API.demo.entities.BuildingIncome;
import Amlaki_API.demo.repositories.BuildingIncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BuildingIncomeService {

    @Autowired
    private BuildingIncomeRepository buildingIncomeRepository;

    public List<BuildingIncome> getAllBuildingIncomes(){

        return buildingIncomeRepository.findAll();
    }

    public BuildingIncome getBuildingIncome(Long id){

        Optional<BuildingIncome> buildingIncome = buildingIncomeRepository.findById(id);
        return buildingIncome.orElse(null);
    }

    public BuildingIncome search(String searchTerm){
        return buildingIncomeRepository.search(searchTerm);
    }

    public BuildingIncome createBuildingIncome(BuildingIncomeDTO buildingIncomeDTO){

        BuildingIncome buildingIncome = new BuildingIncome();

        buildingIncome.setUnit_name(buildingIncomeDTO.getUnitName());
        buildingIncome.setRenter_name(buildingIncomeDTO.getRenterName());
        buildingIncome.setDate(buildingIncomeDTO.getDate());

        return buildingIncomeRepository.save(buildingIncome);
    }

    public BuildingIncome updateBuildingIncome(BuildingIncomeDTO buildingIncomeDTO, Long id){

        BuildingIncome buildingIncome = buildingIncomeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BuildingIncome not found with id: " + id));

        buildingIncome.setUnit_name(buildingIncomeDTO.getUnitName());
        buildingIncome.setRenter_name(buildingIncomeDTO.getRenterName());
        buildingIncome.setDate(buildingIncomeDTO.getDate());

        return buildingIncomeRepository.save(buildingIncome);
    }

    public void delete(Long id) {
        buildingIncomeRepository.deleteById(id);
    }
}

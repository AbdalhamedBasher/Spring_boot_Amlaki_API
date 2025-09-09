package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.BuildingExpenditureDTO;
import Amlaki_API.demo.entities.BuildingExpenditure;
import Amlaki_API.demo.repositories.BuildingExpenditureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BuildingExpenditureService {

    @Autowired
    private BuildingExpenditureRepository buildingExpenditureRepository;

    public List<BuildingExpenditure> getAllBuildingExpenditures(){

        return buildingExpenditureRepository.findAll();

    }

    public Optional<BuildingExpenditure> getBuildingExpenditure(Long id){

        return buildingExpenditureRepository.findById(id);
    }

    public BuildingExpenditure createBuildingExpenditure(BuildingExpenditureDTO buildingExpenditureDTO){

        BuildingExpenditure buildingExpenditure = new BuildingExpenditure();

        buildingExpenditure.setBuilding_id(buildingExpenditureDTO.getBuilding_id());
        buildingExpenditure.setAmount(buildingExpenditureDTO.getAmount());
        buildingExpenditure.setRecipient(buildingExpenditureDTO.getRecipient());
        buildingExpenditure.setDate(buildingExpenditureDTO.getDate());
        buildingExpenditure.setDescription(buildingExpenditureDTO.getDescription());

        return buildingExpenditureRepository.save(buildingExpenditure);

    }

    public BuildingExpenditure updateBuildingExpenditure(BuildingExpenditureDTO buildingExpenditureDTO , Long id){

        BuildingExpenditure buildingExpenditure = buildingExpenditureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BuildingExpenditure not found with id: " + id));

        buildingExpenditure.setBuilding_id(buildingExpenditureDTO.getBuilding_id());
        buildingExpenditure.setRecipient(buildingExpenditureDTO.getRecipient());
        buildingExpenditure.setAmount(buildingExpenditureDTO.getAmount());
        buildingExpenditure.setDate(buildingExpenditureDTO.getDate());
        buildingExpenditure.setDescription(buildingExpenditureDTO.getDescription());

        return buildingExpenditureRepository.save(buildingExpenditure);
    }

    public void delete(Long id) {
        buildingExpenditureRepository.deleteById(id);
    }
}

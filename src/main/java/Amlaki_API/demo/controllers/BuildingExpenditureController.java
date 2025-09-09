package Amlaki_API.demo.controllers;

import Amlaki_API.demo.dto.BuildingExpenditureDTO;
import Amlaki_API.demo.entities.BuildingExpenditure;
import Amlaki_API.demo.services.BuildingExpenditureService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/building_expenditures")
public class BuildingExpenditureController {

    @Autowired
    private BuildingExpenditureService buildingExpenditureService;

    @GetMapping
    public ResponseEntity<Map<String,Object>> getAllBuildingExpenditures(){

        List<BuildingExpenditure> buildingExpenditures = buildingExpenditureService.getAllBuildingExpenditures();

        Map<String, Object> response = new HashMap<>();
        response.put("buildingExpenditures", buildingExpenditures);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String,Object>> getBuildingExpenditure(@PathVariable Long id){

        Optional<BuildingExpenditure> buildingExpenditure = buildingExpenditureService.getBuildingExpenditure(id);

        Map<String , Object> response = new HashMap<>();
        if (buildingExpenditure.isPresent()) {
            response.put("buildingExpenditure", buildingExpenditure.get());
            return ResponseEntity.ok(response);
        } else {
            response.put("message", "Building expenditure not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<Map<String,Object>> createBuildingExpenditure(@Valid @RequestBody BuildingExpenditureDTO buildingExpenditureDTO){

        BuildingExpenditure buildingExpenditure = buildingExpenditureService.createBuildingExpenditure(buildingExpenditureDTO);

        Map<String,Object> response = new HashMap<>();
        response.put("message", "Building expenditure created successfully");
        response.put("buildingExpenditure",buildingExpenditure);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String,Object>> updateBuildingExpenditure(@Valid @RequestBody BuildingExpenditureDTO buildingExpenditureDTO ,@PathVariable Long id){

        try {
            BuildingExpenditure buildingExpenditure = buildingExpenditureService.updateBuildingExpenditure(buildingExpenditureDTO, id);

            Map<String,Object> response = new HashMap<>();
            response.put("message", "Building expenditure updated successfully");
            response.put("buildingExpenditure", buildingExpenditure);

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String,Object> response = new HashMap<>();
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String , Object>> deleteBuildingExpenditure(@PathVariable Long id){

        Optional<BuildingExpenditure> buildingExpenditure = buildingExpenditureService.getBuildingExpenditure(id);
        
        if (!buildingExpenditure.isPresent()) {
            Map<String,Object> response = new HashMap<>();
            response.put("message" , "Building expenditure not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        buildingExpenditureService.delete(id);

        Map<String,Object> response = new HashMap<>();
        response.put("message" , "Building expenditure deleted successfully");

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }

}

package Amlaki_API.demo.controllers;

import Amlaki_API.demo.dto.BuildingIncomeDTO;
import Amlaki_API.demo.entities.BuildingIncome;
import Amlaki_API.demo.services.BuildingIncomeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/building_income")
public class BuildingIncomeController {

    @Autowired
    private BuildingIncomeService buildingIncomeService;

    @GetMapping
    public ResponseEntity<Map<String,Object>> getAllBuildingIncome(){

        List<BuildingIncome> buildingIncomeList = buildingIncomeService.getAllBuildingIncomes();




    }
    @GetMapping("/{id}")
    public ResponseEntity<Map<String , Object>> getBuildingIncome(@PathVariable Long id){

        BuildingIncome buildingIncome = buildingIncomeService.getBuildingIncome(id);
        Map<String, Object> response = new HashMap<>();
        response.put("buildingIncome", buildingIncome);
        return  ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String,Object>> createBuildingIncome(@Valid @RequestBody BuildingIncomeDTO buildingIncomeDTO){

        BuildingIncome buildingIncome = buildingIncomeService.createBuildingIncome(buildingIncomeDTO);

        Map<String,Object> response = new HashMap<>();
        response.put("message","تم الحفظ بنجاح");
        response.put("buildingIncome" , buildingIncome );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String,Object>> updateBuildingIncome(@Valid @RequestBody BuildingIncomeDTO buildingIncomeDTO,@PathVariable Long id){

        BuildingIncome buildingIncome = buildingIncomeService.updateBuildingIncome(buildingIncomeDTO , id);

        Map<String,Object> response = new HashMap<>();
        response.put("message","تم التعديل بنجاح");
        response.put("buildingIncome" , buildingIncome );
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,Object>> delete(@PathVariable Long id){

        buildingIncomeService.delete(id);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "تم الحذف بنجاح");

        return ResponseEntity.ok(response);
    }

}

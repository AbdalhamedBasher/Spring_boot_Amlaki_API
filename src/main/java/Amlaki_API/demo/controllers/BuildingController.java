package Amlaki_API.demo.controllers;

import Amlaki_API.demo.dto.BuildingDTO;
import Amlaki_API.demo.entities.Building;
import Amlaki_API.demo.services.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/buildings")
public class BuildingController {

    @Autowired
    private BuildingService buildingService;

    @GetMapping
    public ResponseEntity<Map<String,Object>> getAllBuildings(){

        List<Building> buildings = buildingService.getAllbuildings();

        Map<String, Object> response = new HashMap<>();

        response.put("buildings" , buildings);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String,Object>> getBuilding(@PathVariable Long id){

        Optional<Building> building = buildingService.getBuilding(id);

        Map<String , Object> response = new HashMap<>();
        if (building.isPresent()) {
            response.put("building", building.get());
        } else {
            response.put("message", "Building not found");
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String , Object>> createBuilding(@Valid @RequestBody BuildingDTO buildingDTO){

        Building building  = buildingService.createBuilding(buildingDTO);

        Map<String , Object> response  = new HashMap<>();
        response.put("message", "تم الحفظ بنجاح");

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String , Object>> updateBuilding(@Valid @RequestBody BuildingDTO buildingDTO ,@PathVariable Long id){

        Building building = buildingService.updateBuilding(buildingDTO, id);

        Map<String , Object> response = new HashMap<>();
        response.put("message", "تم الحفظ بنجاح");
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,Object>> deleteBuilding(@PathVariable Long id){

        buildingService.delete(id);

        Map<String , Object> response = new HashMap<>();
        response.put("message","تم الحذف بنجاح");
        return ResponseEntity.ok(response);
    }
}

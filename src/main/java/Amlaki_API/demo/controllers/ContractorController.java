package Amlaki_API.demo.controllers;

import Amlaki_API.demo.dto.ContractorDTO;
import Amlaki_API.demo.entities.Contractor;
import Amlaki_API.demo.services.ContractorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/contractors")
public class ContractorController {

    @Autowired
    public ContractorService contractorService;

    @GetMapping
    public ResponseEntity<Map<String,Object>> getAllContractors(){

        List<Contractor> contractors = contractorService.getAllContractors();

        Map<String,Object> response = new HashMap<>();
        response.put("contractors",contractors);
        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String,Object>> getContractor(@PathVariable Long id){

        Optional<Contractor> contractor = contractorService.getContractor(id);

        Map<String,Object> response = new HashMap<>();
        response.put("contractor" , contractor);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String,Object>> createContractor(@Valid @RequestBody ContractorDTO contractorDTO){

        Contractor contractor = contractorService.createContractor(contractorDTO);

        Map<String,Object> response = new HashMap<>();
        response.put("message","تم الحفظ بنجاح");
        response.put("contractor",contractor);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public  ResponseEntity<Map<String,Object>> updateContractor(@Valid @RequestBody ContractorDTO contractorDTO,@PathVariable Long id){

        Contractor contractor = contractorService.updateContractor(contractorDTO,id);

        Map<String,Object> response = new HashMap<>();
        response.put("message","تم التحديث بنجاح");
        response.put("contractor",contractor);

        return  ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,Object>> deleteContractor(@PathVariable Long id){

        contractorService.deleteContractor(id);

        Map<String,Object> response = new HashMap<>();
        response.put("message","تم الحذف بنجاح");

        return ResponseEntity.ok(response);
    }
}

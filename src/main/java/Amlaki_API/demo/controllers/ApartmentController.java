package Amlaki_API.demo.controllers;

import Amlaki_API.demo.dto.ApartmentDTO;
import Amlaki_API.demo.entities.Apartment;
import Amlaki_API.demo.services.ApartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/apartments")
public class ApartmentController {

    @Autowired
    private ApartmentService apartmentService;

    @GetMapping
    public ResponseEntity<Map<String , Object>> getAllApartments(){

        List<Apartment> apartments = apartmentService.getAllApartments();

        Map <String , Object> response = new HashMap<>();
        response.put("apartments" , apartments);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getApartment(@PathVariable Long id){

        Optional<Apartment> apartment = apartmentService.getApartmentById(id);

        Map<String, Object> response = new HashMap<>();
        if (apartment.isPresent()) {
            response.put("apartment", apartment.get());
        } else {
            response.put("message", "Apartment not found");
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createApartment(@Valid @RequestBody ApartmentDTO apartmentDTO){

        Apartment apartment = apartmentService.createApartment(apartmentDTO);

        Map<String, Object> response = new HashMap<>();
        response.put("message" , "تم حفظ البيانات");
        response.put("apartment" , apartment);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateApartment(
            @PathVariable Long id,
            @Valid @RequestBody ApartmentDTO apartmentDTO) {
        Apartment apartment = apartmentService.updateApartment(apartmentDTO , id);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "تم تحديث البيانات بنجاح");
        response.put("apartment" , apartment);

        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,Object>> deleteApartment(@PathVariable Long id){
        try{
            apartmentService.deleteApartment(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "تم الحذف بنجاح");
            return ResponseEntity.ok(response);
        } catch ( Exception e){
            Map<String, Object> response = new HashMap<>();
            response.put("error", "حدث خطأ أثناء محاولة حذف الشقة. يرجى المحاولة مرة أخرى.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

}

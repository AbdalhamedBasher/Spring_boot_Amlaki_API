package Amlaki_API.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ApartmentDTO {

    @NotNull(message = " Building id is required")
    private Long buildingId;

    @NotBlank(message= "Renter name is required ")
    @Size(max= 255,message = "Renter name must not exceed 255 characters")
    private String renterName;

    @NotBlank(message = "Unit name is required")
    @Size(max= 255,message = "Unit name must not exceed 255 characters")
    private String unitName;

    @NotNull(message = "Rent value is required")
    @DecimalMin(value = "0.0", message = "Rent value must be at least 0")
    private BigDecimal rentValue;

    @NotNull(message = "Start date is required")
    private LocalDateTime startDate;

    @NotNull(message = "End date is required")
    @Future(message = "End date must be in the future")
    private LocalDateTime endDate;

    // Getters and Setters


    public void setBuildingId(Long buildingId) {
        this.buildingId = buildingId;
    }

    public Long getBuildingId() {
        return buildingId;
    }


    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public String getUnitName(){
        return unitName;
    }

    public void setRentValue(BigDecimal rentValue){
        this.rentValue = rentValue;
    }

    public BigDecimal getRentValue(){
        return rentValue;
    }

    public void setRenterName(String renterName){
        this.renterName = renterName;
    }

    public String getRenterName(){
        return renterName;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public LocalDateTime getStartDate(){
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate){
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate(){
        return endDate;
    }
}

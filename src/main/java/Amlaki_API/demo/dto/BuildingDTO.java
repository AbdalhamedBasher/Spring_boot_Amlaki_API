package Amlaki_API.demo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class BuildingDTO {

    //protected $fillable = ['building_name' , 'building_renting_value' , 'paid_value' ];

    @NotBlank(message="Building name can not be blank")
    @Size(max=255, message="Building name must not exceed 255 characters")
    private String buildingName;

    @NotNull(message = "Building renting value can not be null")
    @DecimalMin(value="0.0", message = "building renting value must be at least 0")
    private BigDecimal buildingRentingValue;

    @NotNull(message = "Paid value can not be null")
    @DecimalMin(value="0.0", message = "paid value must be at least 0")
    private BigDecimal paidValue;



    /*private String buildingName;
    private BigDecimal rentingValue;
    private BigDecimal paidValue;*/

    public void setBuildingName(String buildingName){

        this.buildingName = buildingName;
    }

    public String getBuildingName(){

        return buildingName;
    }

    public void setBuildingRentingValue(BigDecimal buildingRentingValue){

        this.buildingRentingValue = buildingRentingValue;
    }

    public BigDecimal getBuildingRentingValue(){

        return buildingRentingValue;
    }

    public void setPaidValue(BigDecimal paidValue){

        this.paidValue = paidValue;
    }

    public BigDecimal getPaidValue(){

        return paidValue;
    }



}

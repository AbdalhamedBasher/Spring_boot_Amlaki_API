package Amlaki_API.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BuildingIncomeDTO {

    /*protected $fillable = [
            'building_id',
            'renter_name',
            'unit_name',
            'amount',
            'date',
            ];*/
    @NotNull(message = "Building Id can not be Null")
    private Long building_id;

    @NotBlank(message = "Renter name can not be Null")
    @Size(max = 255 , message = "Renter name can not exceed 255 characters")
    private String renter_name;

    @NotBlank(message = "Unit name can not be Null")
    @Size(max = 255 ,  message = "Unit name can not exceed 255 characters")
    private String unit_name;

    @NotNull(message = "Amount can not be Null")
    private BigDecimal amount;

    @NotNull(message = "Date can not be blanck")
    private LocalDateTime date;

}

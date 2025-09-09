package Amlaki_API.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BuildingExpenditureDTO {

    //protected $fillable = ['building_id', 'recipient', 'amount' , 'date' , 'description'];
    @NotNull(message = "Building id can not be Null")
    private Long building_id;

    @NotBlank(message = "Recipient can not be Null")
    @Size(max = 255, message="Recipient can not exceed 255 characters")
    private String recipient;

    @NotNull(message = "Amount can not be Null")
    private BigDecimal amount;

    @NotNull(message = "Date can not be Null")
    private LocalDateTime date;

    @NotBlank(message = "Description can not be Null")
    @Size(max = 255, message = "Description can not exceed 255 characters")
    private String description;

    public void setBuilding_id(Long building_id) {
        this.building_id = building_id;
    }

    public Long getBuilding_id(){
        return building_id;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getRecipient(){
        return recipient;
    }

    public void setDate(LocalDateTime date){
        this.date= date;
    }

    public LocalDateTime getDate(){
        return date;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }
}

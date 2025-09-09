package Amlaki_API.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class ContractorDTO {

    //protected $fillable = ['name' , 'project_id' , 'fee'];

    @NotBlank( message = "Name can not be blanck")
    @Size(max = 255 , message = "Name can not exceed 255 characters")
    private String name;

    @NotNull( message = "Project Id can not be Null")
    private Long project_id;

    @NotNull( message = "Fee can not be Null")
    private BigDecimal fee;

    public void setProject_id(Long project_id) {
        this.project_id = project_id;
    }

    public Long getProject_id() {
        return project_id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setFee(BigDecimal fee){
        this.fee = fee;
    }

    public BigDecimal getFee(){
        return fee;
    }
}

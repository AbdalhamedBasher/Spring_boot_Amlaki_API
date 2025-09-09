package Amlaki_API.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProjectExpenditureDTO {

    //protected $fillable = ['project_id', 'contractor_id', 'amount', 'date'];

    @NotNull( message = "Project Id can not be Null")
    private Long project_id;

    @NotNull( message = "Contractor Id can not be Null")
    private Long contractor_id;

    @NotNull( message = "Amount can not be Null")
    private BigDecimal amount;

    @NotNull( message = "Date can not be Null")
    private LocalDateTime date;

    public void setProject_id(Long project_id){
        this.project_id = project_id;
    }

    public Long getProjectId() {
        return project_id;
    }

    public void setContractorId(Long contractor_id){
        this.contractor_id = contractor_id;
    }

    public Long getContractorId(){
        return contractor_id;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public void setDate(LocalDateTime date){
        this.date = date;
    }

    public LocalDateTime getDate(){
        return date;
    }


}

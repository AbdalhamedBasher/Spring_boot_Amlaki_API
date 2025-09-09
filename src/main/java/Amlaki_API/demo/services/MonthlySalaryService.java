package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.MonthlySalaryDTO;
import Amlaki_API.demo.entities.MonthlySalary;
import Amlaki_API.demo.repositories.MonthlySalaryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MonthlySalaryService {

    private MonthlySalaryRepository monthlySalaryRepository;

    public List<MonthlySalary> getAllMonthlySalaries(){

        return monthlySalaryRepository.findAll();
    }

    public Optional<MonthlySalary> getMonthlySalary(Long id){

        return monthlySalaryRepository.findById(id);
    }

    public MonthlySalary createMonthlySalary(MonthlySalaryDTO monthlySalaryDTO){

        MonthlySalary monthlySalary = new MonthlySalary();

        monthlySalary.setProjec_id(monthlySalaryDTO.getProjectId());
        monthlySalary.setEmployee_id(monthlySalaryDTO.getEmployeeId());
        monthlySalary.setAmpount(monthlySalaryDTO.getAmount());
        monthlySalary.setDate(monthlySalaryDTO.getDate());
        monthlySalary.setMonth(monthlySalaryDTO.getMonth());
        monthlySalary.setDescription(monthlySalaryDTO.getDescription());

        return monthlySalaryRepository.save(monthlySalary);
    }

    public MonthlySalary updateMonthlySalary(MonthlySalaryDTO monthlySalaryDTO , Long id){

        Optional<MonthlySalary> monthlySalary = monthlySalaryRepository.findById(id);

        monthlySalary.setProjec_id(monthlySalaryDTO.getProjectId());
        monthlySalary.setEmployee_id(monthlySalaryDTO.getEmployeeId());
        monthlySalary.setAmpount(monthlySalaryDTO.getAmount());
        monthlySalary.setDate(monthlySalaryDTO.getDate());
        monthlySalary.setMonth(monthlySalaryDTO.getMonth());
        monthlySalary.setDescription(monthlySalaryDTO.getDescription());

        return monthlySalaryRepository.save(monthlySalary);
    }
}

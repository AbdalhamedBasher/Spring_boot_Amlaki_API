package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.ContractorDTO;
import Amlaki_API.demo.entities.Contractor;
import Amlaki_API.demo.repositories.ContractorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContractorService {

    @Autowired
    private ContractorRepository contractorRepository;

    public List<Contractor> getAllContractors(){

        return contractorRepository.findAll();
    }

    public Optional getContractor(Long id){

        return contractorRepository.findById(id);
    }

    public Contractor search(){

        return contractorRepository.search();
    }

    public Contractor createContractor(ContractorDTO contractorDTO){

        Contractor contractor = new Contractor();
        contractor.setName(contractorDTO.getName());
        contractor.setProject_id(contractorDTO.getProject_id());
        contractor.setFee(contractorDTO.getFee());

        return (Contractor) contractorRepository.save(contractor);
    }

    public Contractor updateContractor(ContractorDTO contractorDTO, Long id){

        Optional <Contractor> contractor = contractorRepository.findById(id);

        contractor.setName(contractorDTO.getName());
        contractor.setProject_id(contractorDTO.getProject_id());
        contractor.setFee(contractorDTO.getFee());

        return  (Contractor) contractorRepository.save(contractor);


    }

    public void deleteContractor(Long id) {
    }
}

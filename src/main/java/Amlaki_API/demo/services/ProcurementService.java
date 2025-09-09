package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.ProcurementDTO;
import Amlaki_API.demo.entities.Procurement;
import Amlaki_API.demo.repositories.ProcurementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProcurementService {

    @Autowired
    private ProcurementRepository procurementRepository;

    public List<Procurement> getAllProcurements(){

        return procurementRepository.findAll();
    }

    public Optional<Procurement> getProcurement(Long id){

        return procurementRepository.findById(id);
    }

    public Procurement search(String searchTerm){

        return procurementRepository.search(searchTerm);
    }

    public Procurement createProcurement(ProcurementDTO procurementDTO){

        Procurement procurement = new Procurement();
        procurement.setProject_id(procurementDTO.getProjectId());
        procurement.setReceiver(procurementDTO.getReceiver());
        procurement.setCost(procurementDTO.getCost());
        procurement.setDate(procurementDTO.getDate());

        return procurementRepository.save(procurement);

    }

    public Optional<Procurement> updateProcurement(ProcurementDTO procurementDTO , Long id){

        Optional<Procurement> procurement = procurementRepository.findById(id);

        procurement.setProject_id(procurementDTO.getProjectId());
        procurement.setReceiver(procurementDTO.getReceiver());
        procurement.setReciver(procurementDTO.getCost());
        procurement.setDate(procurementDTO.getDate());

       return procurementRepository.save(procurement);

    }


}

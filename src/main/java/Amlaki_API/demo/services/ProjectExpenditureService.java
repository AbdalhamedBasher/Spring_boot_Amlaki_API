package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.ProjectExpenditureDTO;
import Amlaki_API.demo.entities.ProjectExpenditure;
import Amlaki_API.demo.repositories.ProjectExpenditureRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectExpenditureService {

    private ProjectExpenditureRepository projectExpenditureRepository;

    public List<ProjectExpenditure> getAllProjectExpenditure(){

        return projectExpenditureRepository.findAll();
    }

    public ProjectExpenditure getProjectExpenditure(Long id){

        return projectExpenditureRepository.findById(id);
    }

    public ProjectExpenditure createProjectExpenditure(ProjectExpenditureDTO projectExpenditureDTO){

        ProjectExpenditure projectExpenditure = new ProjectExpenditure();

        projectExpenditure.setProject_id(projectExpenditureDTO.getProjectId());


    }

    public ProjectExpenditure updateProjectExpenditure(ProjectExpenditureDTO projectExpenditureDTO, Long id){


    }
}

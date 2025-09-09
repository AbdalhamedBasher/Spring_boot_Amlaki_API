package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.ProjectDTO;
import Amlaki_API.demo.entities.Project;
import Amlaki_API.demo.repositories.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    private ProjectRepository projectRepository;

    public List<Project> getAllProjects(){

        return projectRepository.findAll();
    }

    public Optional<Project> getProject(Long id){

        return projectRepository.findById(id);
    }

    public Project createProject(ProjectDTO projectDTO){

        Project project = new Project();

        project.setName(projectDTO.getName());
        project.setBudget(projectDTO.getBudget());
        project.setDescription(projectDTO.getDescription());

    }

    public Project updateProject(ProjectDTO projectDTO , Long id){

        Optional<Project> project = projectRepository.findById(id);

        project.setName(projectDTO.getName());
        project.setBudget(projectDTO.getBudget());
        project.setDescription(projectDTO.getDescription());
    }


}

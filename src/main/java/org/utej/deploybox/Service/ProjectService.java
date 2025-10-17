package org.utej.deploybox.Service;

import org.springframework.stereotype.Service;
import org.utej.deploybox.Model.Project;
import org.utej.deploybox.Model.User;
import org.utej.deploybox.Repository.ProjectRepository;
import org.utej.deploybox.Repository.UserRepository;

import java.io.File;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final String STORAGE_BASE = "/storage";
    public ProjectService(ProjectRepository projectRepository, UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }
    public Project createProject(String username, String projectName){
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Username not found"));
        String userFolder = STORAGE_BASE + "/" + user.getUsername();
        String projectFolder = STORAGE_BASE + "/" + projectName;
        File folder = new File(projectFolder);
        if(!folder.exists()&&!folder.mkdirs()){
            throw new RuntimeException("Failed to create project folder");
        }
        Project project = new Project();
        project.setName(projectName);
        project.setUser(user);
        project.setCreated(LocalDateTime.now());
        project.setUser(user);
        return projectRepository.save(project);
    }
}

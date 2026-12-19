package com.devconnect.DevConnect.dto.project;

import java.time.LocalDateTime;
import java.util.List;

public class ProjectResponseDTO {
    private Long id, developerId; private String projectTitle, description, githubUrl; private List<String> techStack; private LocalDateTime createdAt;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getDeveloperId(){return developerId;} public void setDeveloperId(Long v){developerId=v;}
    public String getProjectTitle(){return projectTitle;} public void setProjectTitle(String v){projectTitle=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getGithubUrl(){return githubUrl;} public void setGithubUrl(String v){githubUrl=v;}
    public List<String> getTechStack(){return techStack;} public void setTechStack(List<String> v){techStack=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}

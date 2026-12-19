package com.devconnect.DevConnect.dto.project;

import java.util.List;

public class ProjectRequestDTO {
    private String projectTitle, description, githubUrl;
    private Long developerId;
    private List<String> techStack;
    public String getProjectTitle(){return projectTitle;} public void setProjectTitle(String v){projectTitle=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getGithubUrl(){return githubUrl;} public void setGithubUrl(String v){githubUrl=v;}
    public Long getDeveloperId(){return developerId;} public void setDeveloperId(Long v){developerId=v;}
    public List<String> getTechStack(){return techStack;} public void setTechStack(List<String> v){techStack=v;}
}

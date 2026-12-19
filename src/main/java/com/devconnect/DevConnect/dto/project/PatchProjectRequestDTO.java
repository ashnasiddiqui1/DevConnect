package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.dto.PatchFields;
import com.fasterxml.jackson.annotation.JsonSetter;
import java.util.List;

public class PatchProjectRequestDTO extends PatchFields {
    private String projectTitle, description, githubUrl;
    private Long developerId;
    private List<String> techStack;
    @JsonSetter("projectTitle") public void setProjectTitle(String v){markSupplied("projectTitle");projectTitle=v;} public String getProjectTitle(){return projectTitle;}
    @JsonSetter("description") public void setDescription(String v){markSupplied("description");description=v;} public String getDescription(){return description;}
    @JsonSetter("githubUrl") public void setGithubUrl(String v){markSupplied("githubUrl");githubUrl=v;} public String getGithubUrl(){return githubUrl;}
    @JsonSetter("developerId") public void setDeveloperId(Long v){markSupplied("developerId");developerId=v;} public Long getDeveloperId(){return developerId;}
    @JsonSetter("techStack") public void setTechStack(List<String> v){markSupplied("techStack");techStack=v;} public List<String> getTechStack(){return techStack;}
}

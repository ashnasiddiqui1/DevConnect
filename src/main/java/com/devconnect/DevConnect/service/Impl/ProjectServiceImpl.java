package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.model.*;
import com.devconnect.DevConnect.repository.*;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projects; private final DeveloperRepository developers; private final SkillRepository skills;
    public ProjectServiceImpl(ProjectRepository projects,DeveloperRepository developers,SkillRepository skills){this.projects=projects;this.developers=developers;this.skills=skills;}
    @Transactional(readOnly=true) public List<ProjectResponseDTO> getAllProjects(){return projects.findAll().stream().map(this::toDto).toList();}
    @Transactional(readOnly=true) public ProjectResponseDTO getProjectById(Long id){return toDto(find(id));}
    @Transactional(readOnly=true) public List<ProjectResponseDTO> getProjectsBySkill(String skill){return projects.findBySkill(skill).stream().map(this::toDto).toList();}
    @Transactional(readOnly=true) public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id){if(!developers.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Developer not found");return projects.findByOwner_DeveloperId(id).stream().map(this::toDto).toList();}
    public ProjectResponseDTO createProject(ProjectRequestDTO r){validate(r.getProjectTitle(),r.getDescription(),r.getDeveloperId());Project p=new Project();apply(p,r);return toDto(projects.save(p));}
    public ProjectResponseDTO replaceProject(Long id,UpdateProjectRequestDTO r){validate(r.getProjectTitle(),r.getDescription(),r.getDeveloperId());if(r.getTechStack()==null)bad("techStack is required; use [] to clear it");Project p=find(id);apply(p,r);return toDto(projects.save(p));}
    public ProjectResponseDTO patchProject(Long id,PatchProjectRequestDTO r){Project p=find(id);
        if(r.has("projectTitle")){nonblank(r.getProjectTitle(),"projectTitle");p.setProjectTitle(r.getProjectTitle());}
        if(r.has("description")){nonblank(r.getDescription(),"description");p.setDescription(r.getDescription());}
        if(r.has("developerId")){if(r.getDeveloperId()==null)bad("developerId cannot be null");p.setOwner(developer(r.getDeveloperId()));}
        if(r.has("githubUrl"))p.setGithubUrl(r.getGithubUrl());
        if(r.has("techStack")){if(r.getTechStack()==null)bad("techStack cannot be null; use [] to clear it");p.setTechStack(resolveSkills(r.getTechStack()));}
        return toDto(projects.save(p));
    }
    private void apply(Project p,ProjectRequestDTO r){p.setProjectTitle(r.getProjectTitle());p.setDescription(r.getDescription());p.setGithubUrl(r.getGithubUrl());p.setOwner(developer(r.getDeveloperId()));p.setTechStack(resolveSkills(r.getTechStack()));}
    private Developer developer(Long id){return developers.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Developer "+id+" not found"));}
    private Project find(Long id){return projects.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Project not found"));}
    private List<Skill> resolveSkills(List<String> names){if(names==null)return List.of();return names.stream().map(String::trim).filter(s->!s.isEmpty()).distinct().map(n->skills.findByNameIgnoreCase(n).orElseGet(()->skills.save(new Skill(n,"General")))).toList();}
    private ProjectResponseDTO toDto(Project p){ProjectResponseDTO d=new ProjectResponseDTO();d.setId(p.getProjectId());d.setProjectTitle(p.getProjectTitle());d.setDescription(p.getDescription());d.setDeveloperId(p.getOwner().getDeveloperId());d.setGithubUrl(p.getGithubUrl());d.setTechStack(p.getTechStack()==null?List.of():p.getTechStack().stream().map(Skill::getName).sorted().toList());d.setCreatedAt(p.getCreatedAt());return d;}
    private static void validate(String title,String description,Long developerId){nonblank(title,"projectTitle");nonblank(description,"description");if(developerId==null)bad("developerId is required");}
    private static void nonblank(String s,String field){if(s==null||s.isBlank())bad(field+" cannot be null or blank");}
    private static void bad(String msg){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,msg);}
}

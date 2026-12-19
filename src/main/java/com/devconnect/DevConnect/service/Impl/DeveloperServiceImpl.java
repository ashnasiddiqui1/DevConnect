package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developers;
    private final SkillRepository skills;
    public DeveloperServiceImpl(DeveloperRepository developers, SkillRepository skills) { this.developers=developers; this.skills=skills; }

    @Transactional(readOnly=true) public List<DeveloperResponseDTO> getAllDevelopers(){return developers.findAll().stream().map(DeveloperResponseDTO::from).toList();}
    @Transactional(readOnly=true) public DeveloperResponseDTO getDeveloperById(Long id){return DeveloperResponseDTO.from(find(id));}
    @Transactional(readOnly=true) public List<DeveloperResponseDTO> getDevelopersBySkill(String skill){return developers.getDeveloperBySkill(skill).stream().map(DeveloperResponseDTO::from).toList();}

    public DeveloperResponseDTO createDeveloper(CreateDeveloperRequestDTO r){
        if(developers.existsByEmailOrPhoneNumber(r.getEmail(),r.getPhoneNumber())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email or phone number already exists");
        Developer d=new Developer(); d.setName(r.getName()); d.setEmail(r.getEmail()); d.setPhoneNumber(r.getPhoneNumber()); d.setBio(r.getBio()); d.setGitHubURL(r.getGithubUrl()); d.setLinkedInURL(r.getLinkedInUrl()); d.setYearsOfExperience(r.getYearsOfExperience());
        d.setSkills(resolveSkills(r.getSkills())); return DeveloperResponseDTO.from(developers.save(d));
    }
    public DeveloperResponseDTO replaceDeveloper(Long id,UpdateDeveloperRequestDTO r){
        required(r.getName(),"name"); required(r.getEmail(),"email"); required(r.getPhoneNumber(),"phoneNumber"); required(r.getBio(),"bio"); required(r.getYearsOfExperience(),"yearsOfExperience"); required(r.getSkills(),"skills");
        Developer d=find(id); checkUnique(d,r.getEmail(),r.getPhoneNumber());
        d.setName(r.getName()); d.setEmail(r.getEmail()); d.setPhoneNumber(r.getPhoneNumber()); d.setBio(r.getBio()); d.setGitHubURL(r.getGithubUrl()); d.setLinkedInURL(r.getLinkedInUrl()); d.setYearsOfExperience(r.getYearsOfExperience()); d.setSkills(resolveSkills(r.getSkills()));
        return DeveloperResponseDTO.from(developers.save(d));
    }
    public DeveloperResponseDTO patchDeveloper(Long id,PatchDeveloperRequestDTO r){
        Developer d=find(id);
        if(r.has("name")){required(r.getName(),"name");d.setName(r.getName());}
        if(r.has("email")){required(r.getEmail(),"email");d.setEmail(r.getEmail());}
        if(r.has("phoneNumber")){required(r.getPhoneNumber(),"phoneNumber");d.setPhoneNumber(r.getPhoneNumber());}
        checkUnique(d,d.getEmail(),d.getPhoneNumber());
        if(r.has("bio")){required(r.getBio(),"bio");d.setBio(r.getBio());}
        if(r.has("yearsOfExperience")){required(r.getYearsOfExperience(),"yearsOfExperience");if(r.getYearsOfExperience()<0 || r.getYearsOfExperience()>60) invalid("yearsOfExperience must be between 0 and 60");d.setYearsOfExperience(r.getYearsOfExperience());}
        if(r.has("githubUrl"))d.setGitHubURL(r.getGithubUrl()); if(r.has("linkedInUrl"))d.setLinkedInURL(r.getLinkedInUrl());
        if(r.has("skills")){required(r.getSkills(),"skills");d.setSkills(resolveSkills(r.getSkills()));}
        return DeveloperResponseDTO.from(developers.save(d));
    }
    private Developer find(Long id){return developers.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Developer not found"));}
    private List<Skill> resolveSkills(List<String> names){if(names==null)return List.of();return names.stream().map(String::trim).filter(s->!s.isEmpty()).distinct().map(n->skills.findByNameIgnoreCase(n).orElseGet(()->skills.save(new Skill(n,"General")))).toList();}
    private void checkUnique(Developer d,String email,String phone){developers.findByEmail(email).filter(x->!x.getDeveloperId().equals(d.getDeveloperId())).ifPresent(x->{throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists");});developers.findAll().stream().filter(x->phone.equals(x.getPhoneNumber())&&!x.getDeveloperId().equals(d.getDeveloperId())).findAny().ifPresent(x->{throw new ResponseStatusException(HttpStatus.CONFLICT,"Phone number already exists");});}
    private static void required(Object v,String field){if(v==null || (v instanceof String s && s.isBlank()))invalid(field+" cannot be null or blank");}
    private static void invalid(String m){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,m);}
}

package com.devconnect.DevConnect.dto.developer;

import com.devconnect.DevConnect.dto.PatchFields;
import com.fasterxml.jackson.annotation.JsonSetter;
import java.util.List;

public class PatchDeveloperRequestDTO extends PatchFields {
    private String name, email, phoneNumber, bio, githubUrl, linkedInUrl;
    private Double yearsOfExperience;
    private List<String> skills;
    @JsonSetter("name") public void setName(String v){markSupplied("name");name=v;} public String getName(){return name;}
    @JsonSetter("email") public void setEmail(String v){markSupplied("email");email=v;} public String getEmail(){return email;}
    @JsonSetter("phoneNumber") public void setPhoneNumber(String v){markSupplied("phoneNumber");phoneNumber=v;} public String getPhoneNumber(){return phoneNumber;}
    @JsonSetter("bio") public void setBio(String v){markSupplied("bio");bio=v;} public String getBio(){return bio;}
    @JsonSetter("githubUrl") public void setGithubUrl(String v){markSupplied("githubUrl");githubUrl=v;} public String getGithubUrl(){return githubUrl;}
    @JsonSetter("linkedInUrl") public void setLinkedInUrl(String v){markSupplied("linkedInUrl");linkedInUrl=v;} public String getLinkedInUrl(){return linkedInUrl;}
    @JsonSetter("yearsOfExperience") public void setYearsOfExperience(Double v){markSupplied("yearsOfExperience");yearsOfExperience=v;} public Double getYearsOfExperience(){return yearsOfExperience;}
    @JsonSetter("skills") public void setSkills(List<String> v){markSupplied("skills");skills=v;} public List<String> getSkills(){return skills;}
}

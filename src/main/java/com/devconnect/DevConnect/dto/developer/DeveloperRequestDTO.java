package com.devconnect.DevConnect.dto.developer;

import java.util.List;

public class DeveloperRequestDTO {
    private String name, email, phoneNumber, bio, githubUrl, linkedInUrl;
    private Double yearsOfExperience;
    private List<String> skills;
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPhoneNumber(){return phoneNumber;} public void setPhoneNumber(String v){phoneNumber=v;}
    public String getBio(){return bio;} public void setBio(String v){bio=v;}
    public String getGithubUrl(){return githubUrl;} public void setGithubUrl(String v){githubUrl=v;}
    public String getLinkedInUrl(){return linkedInUrl;} public void setLinkedInUrl(String v){linkedInUrl=v;}
    public Double getYearsOfExperience(){return yearsOfExperience;} public void setYearsOfExperience(Double v){yearsOfExperience=v;}
    public List<String> getSkills(){return skills;} public void setSkills(List<String> v){skills=v;}
}
